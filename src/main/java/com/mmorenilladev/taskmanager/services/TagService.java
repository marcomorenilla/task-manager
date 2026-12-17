package com.mmorenilladev.taskmanager.services;

import java.util.List;

import com.mmorenilladev.taskmanager.dtos.request.TagRequestDTO;
import com.mmorenilladev.taskmanager.dtos.response.TagResponseDTO;


/**
 * Interfaz del servicio de etiquetas.
 * 
 * @author Marco Antonio Morenilla
 * @version 1.0
 */
public interface TagService {

    /**
     * Devuelve una lista con todas las etiquetas.
     * 
     * @return Lista de etiquetas.
     */
    List<TagResponseDTO> findAll();


    /**
     * Devuelve una etiqueta por su ID.
     * 
     * @param id ID de la etiqueta.
     * @return Etiqueta encontrada.
     * @throws TagNotFoundException Si la etiqueta no se encuentra.
     */
    TagResponseDTO findById(Long id);


    /**
     * Crea una nueva etiqueta.
     * 
     * @param tagRequestDTO Datos de la etiqueta a crear.
     * @return Etiqueta creada.
     */
    TagResponseDTO create(TagRequestDTO tagRequestDTO);


    /**
     * Actualiza una etiqueta existente.
     * 
     * @param id            ID de la etiqueta a actualizar.
     * @param tagRequestDTO Datos de la etiqueta a actualizar.
     * @return Etiqueta actualizada.
     * @throws TagNotFoundException Si la etiqueta no se encuentra.
     */
    TagResponseDTO update(Long id, TagRequestDTO tagRequestDTO);

    /**
     * Elimina una etiqueta por su ID.
     * 
     * @param id ID de la etiqueta a eliminar.
     * @return Etiqueta eliminada.
     * @throws TagNotFoundException Si la etiqueta no se encuentra.
     */
    TagResponseDTO delete(Long id);
}
