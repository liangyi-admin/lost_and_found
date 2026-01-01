package org.example.lost.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.example.lost.entity.Kind;
import org.example.lost.entity.dto.KindDTO;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface KindMapper {

    List<KindDTO> selectList();

    int insert(Kind kind);

    int delete(String kindId);
}
