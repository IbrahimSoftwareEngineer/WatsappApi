package com.aps.service.mapper;

import com.aps.domain.BotSession;
import com.aps.service.dto.BotSessionDTO;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-29T14:58:49+0530",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.44.0.v20251118-1623, environment: Java 21.0.9 (Eclipse Adoptium)"
)
@Component
public class BotSessionMapperImpl implements BotSessionMapper {

    @Override
    public BotSession toEntity(BotSessionDTO dto) {
        if ( dto == null ) {
            return null;
        }

        BotSession botSession = new BotSession();

        botSession.setId( dto.getId() );
        botSession.setWaPhoneNumber( dto.getWaPhoneNumber() );
        botSession.setCurrentState( dto.getCurrentState() );
        botSession.setSessionData( dto.getSessionData() );
        botSession.setLastActiveAt( dto.getLastActiveAt() );

        return botSession;
    }

    @Override
    public BotSessionDTO toDto(BotSession entity) {
        if ( entity == null ) {
            return null;
        }

        BotSessionDTO botSessionDTO = new BotSessionDTO();

        botSessionDTO.setId( entity.getId() );
        botSessionDTO.setWaPhoneNumber( entity.getWaPhoneNumber() );
        botSessionDTO.setCurrentState( entity.getCurrentState() );
        botSessionDTO.setSessionData( entity.getSessionData() );
        botSessionDTO.setLastActiveAt( entity.getLastActiveAt() );

        return botSessionDTO;
    }

    @Override
    public List<BotSession> toEntity(List<BotSessionDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<BotSession> list = new ArrayList<BotSession>( dtoList.size() );
        for ( BotSessionDTO botSessionDTO : dtoList ) {
            list.add( toEntity( botSessionDTO ) );
        }

        return list;
    }

    @Override
    public List<BotSessionDTO> toDto(List<BotSession> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<BotSessionDTO> list = new ArrayList<BotSessionDTO>( entityList.size() );
        for ( BotSession botSession : entityList ) {
            list.add( toDto( botSession ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(BotSession entity, BotSessionDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getWaPhoneNumber() != null ) {
            entity.setWaPhoneNumber( dto.getWaPhoneNumber() );
        }
        if ( dto.getCurrentState() != null ) {
            entity.setCurrentState( dto.getCurrentState() );
        }
        if ( dto.getSessionData() != null ) {
            entity.setSessionData( dto.getSessionData() );
        }
        if ( dto.getLastActiveAt() != null ) {
            entity.setLastActiveAt( dto.getLastActiveAt() );
        }
    }
}
