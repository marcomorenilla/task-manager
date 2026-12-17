package com.mmorenilladev.taskmanager.services.impl;

import java.text.MessageFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mmorenilladev.taskmanager.dtos.request.TaskRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.PagedResponseDTO;
import com.mmorenilladev.taskmanager.dtos.response.TaskResponseDTO;
import com.mmorenilladev.taskmanager.exceptions.PageSizeException;
import com.mmorenilladev.taskmanager.exceptions.TaskNotFoundException;
import com.mmorenilladev.taskmanager.mappers.TaskMapper;
import com.mmorenilladev.taskmanager.models.Category;
import com.mmorenilladev.taskmanager.models.Tag;
import com.mmorenilladev.taskmanager.models.Task;
import com.mmorenilladev.taskmanager.models.TaskPriority;
import com.mmorenilladev.taskmanager.models.TaskStatus;
import com.mmorenilladev.taskmanager.repositories.CategoryRepository;
import com.mmorenilladev.taskmanager.repositories.TagRepository;
import com.mmorenilladev.taskmanager.repositories.TaskRepository;
import com.mmorenilladev.taskmanager.services.TaskService;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

import jakarta.transaction.Transactional;

/**
 * Implementación del servicio de tareas.
 *
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Service
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    /**
     * Implementación del servicio de tareas.
     * 
     * @param taskRepository     Repositorio de tareas.
     * @param categoryRepository Repositorio de categorías.
     * @param tagRepository      Repositorio de etiquetas.
     */
    public TaskServiceImpl(TaskRepository taskRepository, CategoryRepository categoryRepository,
            TagRepository tagRepository) {
        this.taskRepository = taskRepository;
        this.categoryRepository = categoryRepository;
        this.tagRepository = tagRepository;
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    @Override
    public List<TaskResponseDTO> findAll() {
        List<Task> tasks = taskRepository.findAll();
        List<TaskResponseDTO> taskResponseDTOs = new ArrayList<>();
        for (Task task : tasks) {
            taskResponseDTOs.add(TaskMapper.toResponseDTO(task));
        }
        return taskResponseDTOs;
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    @Override
    public PagedResponseDTO<TaskResponseDTO> findAll(int page, int size, String sort) {
        if (size > TaskUtils.PAGE_MAX_SIZE) {
            throw new PageSizeException(TaskUtils.TASK_OVERSIZE_MESSAGE);
        }

        String[] sortArray = sort.split(",");
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(new Sort.Order(Sort.Direction.fromString(sortArray[1]), sortArray[0])));
        return TaskMapper.toPagedResponseDTO(taskRepository.findAll(pageable));
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     * 
     */
    @Override
    public TaskResponseDTO findById(Long id) {
        Optional<Task> task = taskRepository.findById(id);
        if (task.isPresent()) {
            return TaskMapper.toResponseDTO(task.get());
        } else {
            throw new TaskNotFoundException(MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id));
        }
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public TaskResponseDTO create(TaskRequestDTO taskRequestDTO) {
        Task task = TaskMapper.toEntity(taskRequestDTO);

        if (taskRequestDTO.getCategoryId() != null) {
            Optional<Category> category = categoryRepository.findById(taskRequestDTO.getCategoryId());
            if (category.isEmpty()) {
                throw new IllegalArgumentException(
                        TaskUtils.CATEGORY_NOT_FOUND_MESSAGE + taskRequestDTO.getCategoryId());
            }
            task.setCategory(category.get());

        }

        if (taskRequestDTO.getTagIds() != null) {
            List<Tag> tags = new ArrayList<>();
            for (Long tagId : taskRequestDTO.getTagIds()) {
                Optional<Tag> tag = tagRepository.findById(tagId);
                if (tag.isEmpty()) {
                    throw new IllegalArgumentException(TaskUtils.TAG_NOT_FOUND_MESSAGE + tagId);
                }
                tags.add(tag.get());
            }
            task.setTags(tags);
        }
        return TaskMapper.toResponseDTO(taskRepository.save(task));
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     * 
     */
    @Override
    @Transactional
    public TaskResponseDTO update(Long id, TaskRequestDTO taskRequestDTO) {

        Optional<Task> existingTask = taskRepository.findById(id);
        if (existingTask.isEmpty()) {
            throw new TaskNotFoundException(TaskUtils.TASK_NOT_FOUND_MESSAGE);
        }
        Task foundTask = existingTask.get();
        Task task = TaskMapper.toEntity(taskRequestDTO);
        foundTask.setTitle(task.getTitle());
        foundTask.setDescription(task.getDescription());
        foundTask.setStatus(task.getStatus());
        foundTask.setPriority(task.getPriority());
        foundTask.setDueDate(task.getDueDate());

        if (taskRequestDTO.getCategoryId() != null) {
            Optional<Category> category = categoryRepository.findById(taskRequestDTO.getCategoryId());
            if (category.isEmpty()) {
                throw new IllegalArgumentException(
                        TaskUtils.CATEGORY_NOT_FOUND_MESSAGE + taskRequestDTO.getCategoryId());
            }
            foundTask.setCategory(category.get());
        }

        if (taskRequestDTO.getTagIds() != null) {
            List<Tag> tags = new ArrayList<>();
            for (Long tagId : taskRequestDTO.getTagIds()) {
                Optional<Tag> tag = tagRepository.findById(tagId);
                if (tag.isEmpty()) {
                    throw new IllegalArgumentException(TaskUtils.TAG_NOT_FOUND_MESSAGE + tagId);
                }
                tags.add(tag.get());
            }
            foundTask.setTags(tags);
        }
        return TaskMapper.toResponseDTO(taskRepository.save(foundTask));

    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     * 
     */
    @Override
    @Transactional
    public TaskResponseDTO delete(Long id) {
        Optional<Task> task = taskRepository.findById(id);
        if (task.isPresent()) {
            taskRepository.delete(task.get());
            return TaskMapper.toResponseDTO(task.get());
        } else {
            throw new TaskNotFoundException(MessageFormat.format(TaskUtils.TASK_NOT_FOUND_MESSAGE, id));
        }
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    @Override
    public List<TaskResponseDTO> findByStatus(TaskStatus status) {
        List<Task> tasks = taskRepository.findByStatus(status);
        if (tasks.isEmpty()) {
            throw new TaskNotFoundException(TaskUtils.TASK_NOT_FOUND_MESSAGE);
        } else {
            List<TaskResponseDTO> taskResponseDTOs = new ArrayList<>();
            for (Task task : tasks) {
                taskResponseDTOs.add(TaskMapper.toResponseDTO(task));
            }
            return taskResponseDTOs;
        }
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    @Override
    public List<TaskResponseDTO> findByPriority(TaskPriority priority) {
        List<Task> tasks = taskRepository.findByPriority(priority);
        if (tasks.isEmpty()) {
            throw new TaskNotFoundException(TaskUtils.TASK_NOT_FOUND_MESSAGE);
        } else {
            List<TaskResponseDTO> taskResponseDTOs = new ArrayList<>();
            for (Task task : tasks) {
                taskResponseDTOs.add(TaskMapper.toResponseDTO(task));
            }
            return taskResponseDTOs;
        }
    }

    /**
     * Implementación del servicio de tareas.
     * 
     * {@inheritDoc}
     */
    public PagedResponseDTO<TaskResponseDTO> findByStatusAndPriority(TaskStatus status, TaskPriority priority, int page,
            int size,
            String sort) {
        if (size > TaskUtils.PAGE_MAX_SIZE) {
            throw new PageSizeException(TaskUtils.TASK_OVERSIZE_MESSAGE);
        }
        String[] sortArray = sort.split(",");
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(new Sort.Order(Sort.Direction.fromString(sortArray[1]), sortArray[0])));
        return TaskMapper.toPagedResponseDTO(taskRepository.findByStatusAndPriority(status, priority, pageable));
    }

    /**
     * 
     * Implementación del servicio de tareas.
     * {@inheritDoc}
     */
    @Override
    public PagedResponseDTO<TaskResponseDTO> findByCategoryId(Long categoryId, int page, int size, String sort) {
        if (size > TaskUtils.PAGE_MAX_SIZE) {
            throw new PageSizeException(TaskUtils.TASK_OVERSIZE_MESSAGE);
        }
        String[] sortArray = sort.split(",");
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(new Sort.Order(Sort.Direction.fromString(sortArray[1]), sortArray[0])));
        return TaskMapper.toPagedResponseDTO(taskRepository.findByCategoryId(categoryId, pageable));

    }

    /**
     * Implementación del servicio de tareas.
     * {@inheritDoc}
     */
    @Override
    public PagedResponseDTO<TaskResponseDTO> findByTagId(Long tagId, int page, int size, String sort) {
        if (size > TaskUtils.PAGE_MAX_SIZE) {
            throw new PageSizeException(TaskUtils.TASK_OVERSIZE_MESSAGE);
        }
        String[] sortArray = sort.split(",");
        Pageable pageable = PageRequest.of(page, size,
                Sort.by(new Sort.Order(Sort.Direction.fromString(sortArray[1]), sortArray[0])));
        return TaskMapper.toPagedResponseDTO(taskRepository.findByTagId(tagId, pageable));
    }

    /**
     * Implementación del servicio de tareas.
     * {@inheritDoc}
     */
    @Override
    public List<TaskResponseDTO> findByDueDateBefore(LocalDate date) {
        List<Task> tasks = taskRepository.findByDueDateBefore(date);
        if (tasks.isEmpty()) {
            throw new TaskNotFoundException(TaskUtils.TASK_NOT_FOUND_MESSAGE);
        } else {
            List<TaskResponseDTO> taskResponseDTOs = new ArrayList<>();
            for (Task task : tasks) {
                taskResponseDTOs.add(TaskMapper.toResponseDTO(task));
            }
            return taskResponseDTOs;
        }
    }

    /**
     * Implementación del servicio de tareas.
     * {@inheritDoc}
     */
    @Override
    public Long countByStatus(TaskStatus status) {
        return taskRepository.countByStatus(status);
    }

}