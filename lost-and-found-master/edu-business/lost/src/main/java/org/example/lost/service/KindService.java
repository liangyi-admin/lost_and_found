package org.example.lost.service;

import org.example.lost.entity.dto.KindDTO;

import java.util.List;

public interface KindService {
    List<KindDTO> getList();

    int addKind(KindDTO kindDTO);

    int delete(String kindId);
}
