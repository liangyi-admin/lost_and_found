package org.example.lost.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.example.domain.Result;
import org.example.lost.entity.dto.TodayDTO;
import org.example.lost.service.StatisticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * @Author wsen
 * @Date 2021/5/29 15:29
 * @Version 1.0
 */
@RestController
@RequestMapping("/core")
@Api(tags = "统计模块")
public class StatisticsController {
    @Autowired
    StatisticsService statisticsService;


    @GetMapping("/statistics/today")
    @ApiOperation("统计当天的信息")
    public Result<TodayDTO> today(){
        TodayDTO todayDTO = statisticsService.todayInfo();
        if(todayDTO != null){
            return Result.success(todayDTO);
        }
        return Result.fail("无法统计");
    }
}
