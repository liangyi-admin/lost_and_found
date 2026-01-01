package org.example.lost.service.impl;

import org.example.lost.entity.dto.TodayDTO;
import org.example.lost.mapper.FoundMapper;
import org.example.lost.mapper.LostMapper;
import org.example.lost.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @Author wsen
 * @Date 2021/5/29 15:41
 * @Version 1.0
 */
@Service
public class StatisticsServiceImpl implements StatisticsService {
    @Autowired
    FoundMapper foundMapper;

    @Autowired
    LostMapper lostMapper;



    @Override
    public TodayDTO todayInfo() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = new Date(System.currentTimeMillis());
        String format = simpleDateFormat.format(date);
        int foundNum = foundMapper.selectToday(format);
        int lostNum = lostMapper.selectToday(format);
        int currentLostNum = lostMapper.selectCurrent();
        int currentFoundNum = foundMapper.selectCurrent();
        int lostSum = lostMapper.selectSum();
        int foundSum = foundMapper.selectSum();
        TodayDTO todayDTO = new TodayDTO();
        todayDTO.setFoundNum(foundNum);
        todayDTO.setLostNum(lostNum);
        todayDTO.setCurrentFoundNum(currentFoundNum);
        todayDTO.setCurrentLostNum(currentLostNum);
        todayDTO.setLostSum(lostSum);
        todayDTO.setFoundSum(foundSum);
        return todayDTO;
    }
}
