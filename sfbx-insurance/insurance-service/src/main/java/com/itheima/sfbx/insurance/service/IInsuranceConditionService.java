package com.itheima.sfbx.insurance.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.sfbx.insurance.dto.InsuranceConditionVO;
import com.itheima.sfbx.insurance.pojo.InsuranceCondition;

import java.util.List;

/**
 * @Description：保险筛选项服务类
 */
public interface IInsuranceConditionService extends IService<InsuranceCondition> {



    /**
     * @Description 保险筛选项新增
     * @param insuranceConditionListVOs 保险筛选项查询条件
     * @return InsuranceConditionVO
     */
    Boolean save(List<InsuranceConditionVO> insuranceConditionListVOs);

    /**
     * @Description 保险筛选项修改
     * @param insuranceConditionVOs 保险筛选项对象
     * @return InsuranceConditionVO
     */
    Boolean update(List<InsuranceConditionVO> insuranceConditionVOs);


    /**
     * @description 多条件查询保险筛选项列表
     * @param insuranceConditionVO 查询条件
     * @return: List<InsuranceConditionVO>
     */
    List<InsuranceConditionVO> findList(InsuranceConditionVO insuranceConditionVO);

}
