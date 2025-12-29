package com.aps.service.mapper;

import com.aps.domain.TeamMember;
import com.aps.service.dto.TeamMemberDTO;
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
public class TeamMemberMapperImpl implements TeamMemberMapper {

    @Override
    public TeamMember toEntity(TeamMemberDTO dto) {
        if ( dto == null ) {
            return null;
        }

        TeamMember teamMember = new TeamMember();

        teamMember.setId( dto.getId() );
        teamMember.setName( dto.getName() );
        teamMember.setWaPhoneNumber( dto.getWaPhoneNumber() );
        teamMember.setPhoneNumber( dto.getPhoneNumber() );
        teamMember.setRole( dto.getRole() );
        teamMember.setIsActive( dto.getIsActive() );

        return teamMember;
    }

    @Override
    public TeamMemberDTO toDto(TeamMember entity) {
        if ( entity == null ) {
            return null;
        }

        TeamMemberDTO teamMemberDTO = new TeamMemberDTO();

        teamMemberDTO.setId( entity.getId() );
        teamMemberDTO.setName( entity.getName() );
        teamMemberDTO.setWaPhoneNumber( entity.getWaPhoneNumber() );
        teamMemberDTO.setPhoneNumber( entity.getPhoneNumber() );
        teamMemberDTO.setRole( entity.getRole() );
        teamMemberDTO.setIsActive( entity.getIsActive() );

        return teamMemberDTO;
    }

    @Override
    public List<TeamMember> toEntity(List<TeamMemberDTO> dtoList) {
        if ( dtoList == null ) {
            return null;
        }

        List<TeamMember> list = new ArrayList<TeamMember>( dtoList.size() );
        for ( TeamMemberDTO teamMemberDTO : dtoList ) {
            list.add( toEntity( teamMemberDTO ) );
        }

        return list;
    }

    @Override
    public List<TeamMemberDTO> toDto(List<TeamMember> entityList) {
        if ( entityList == null ) {
            return null;
        }

        List<TeamMemberDTO> list = new ArrayList<TeamMemberDTO>( entityList.size() );
        for ( TeamMember teamMember : entityList ) {
            list.add( toDto( teamMember ) );
        }

        return list;
    }

    @Override
    public void partialUpdate(TeamMember entity, TeamMemberDTO dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getId() != null ) {
            entity.setId( dto.getId() );
        }
        if ( dto.getName() != null ) {
            entity.setName( dto.getName() );
        }
        if ( dto.getWaPhoneNumber() != null ) {
            entity.setWaPhoneNumber( dto.getWaPhoneNumber() );
        }
        if ( dto.getPhoneNumber() != null ) {
            entity.setPhoneNumber( dto.getPhoneNumber() );
        }
        if ( dto.getRole() != null ) {
            entity.setRole( dto.getRole() );
        }
        if ( dto.getIsActive() != null ) {
            entity.setIsActive( dto.getIsActive() );
        }
    }

    @Override
    public TeamMemberDTO toDtoTeamMemberName(TeamMember teamMember) {
        if ( teamMember == null ) {
            return null;
        }

        TeamMemberDTO teamMemberDTO = new TeamMemberDTO();

        teamMemberDTO.setId( teamMember.getId() );
        teamMemberDTO.setName( teamMember.getName() );

        return teamMemberDTO;
    }
}
