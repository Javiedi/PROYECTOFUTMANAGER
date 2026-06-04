package PROYECTOFUTMANAGER.Mapper;

import PROYECTOFUTMANAGER.DTO.JugadorDTO;
import PROYECTOFUTMANAGER.Entidades.Jugador;
import org.mapstruct.Mapper;

// Añadimos el uso de nombres completos para evitar ambigüedades
@Mapper(componentModel = "spring", imports = { Jugador.class, JugadorDTO.class })
public interface JugadorMapper {

    JugadorDTO toDto(Jugador jugador);

    Jugador toEntity(JugadorDTO dto);
}