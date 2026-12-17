package com.mmorenilladev.taskmanager.services.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mmorenilladev.taskmanager.dtos.request.TagRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.TagResponseDTO;
import com.mmorenilladev.taskmanager.mappers.TagMapper;
import com.mmorenilladev.taskmanager.models.Tag;
import com.mmorenilladev.taskmanager.repositories.TagRepository;
import com.mmorenilladev.taskmanager.services.TagService;
import com.mmorenilladev.taskmanager.utils.TaskUtils;

/**
 * Implementación del servicio de etiquetas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
@Service
public class TagServiceImpl implements TagService {

    private final TagRepository tagRepository;

    /**
     * Constructor de la clase.
     * 
     * @param tagRepository Repositorio de etiquetas.
     */
    public TagServiceImpl(TagRepository tagRepository) {
        this.tagRepository = tagRepository;
    }

    /**
     * {@inheritdoc}
     * 
     * Implementación del servicio etiquetas
     */

    @Override
    public List<TagResponseDTO> findAll() {
        List<Tag> tags = tagRepository.findAll();
        List<TagResponseDTO> tagResponseDTOs = new ArrayList<>();
        for (Tag tag : tags) {
            tagResponseDTOs.add(TagMapper.toResponse(tag));
        }
        return tagResponseDTOs;
    }

    /**
     * {@inheritdoc}
     * 
     * Implementación del servicio etiquetas
     */
    @Override
    public TagResponseDTO findById(Long id) {
        Optional<Tag> tag = tagRepository.findById(id);
        if (tag.isEmpty()) {
            throw new NoSuchElementException(TaskUtils.TAG_NOT_FOUND_MESSAGE + id);
        }
        return TagMapper.toResponse(tag.get());
    }

    /**
     * {@inheritdoc}
     * 
     * Implementación del servicio etiquetas
     */
    @Override
    public TagResponseDTO create(TagRequestDTO tagRequestDTO) {
        Tag tag = TagMapper.toEntity(tagRequestDTO);
        tag = tagRepository.save(tag);
        return TagMapper.toResponse(tag);
    }

    /**
     * {@inheritdoc}
     * 
     * Implementación del servicio etiquetas
     */
    @Override
    public TagResponseDTO update(Long id, TagRequestDTO tagRequestDTO) {
        Optional<Tag> updatedTag = tagRepository.findById(id);
        if (updatedTag.isEmpty()) {
            throw new NoSuchElementException(TaskUtils.TAG_NOT_FOUND_MESSAGE + id);
        }
        Tag tag = updatedTag.get();
        tag.setName(tagRequestDTO.getName());
        tag = tagRepository.save(tag);
        return TagMapper.toResponse(tag);
    }

    /**
     * {@inheritdoc}
     * 
     * Implementación del servicio etiquetas
     */
    @Override
    public TagResponseDTO delete(Long id) {
        Optional<Tag> tag = tagRepository.findById(id);
        if (tag.isEmpty()) {
            throw new NoSuchElementException(TaskUtils.TAG_NOT_FOUND_MESSAGE + id);
        }
        tagRepository.delete(tag.get());
        return TagMapper.toResponse(tag.get());
    }
}
