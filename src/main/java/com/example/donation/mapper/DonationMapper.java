package com.example.donation.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.donation.entity.Donation;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface DonationMapper extends BaseMapper<Donation> {
}
