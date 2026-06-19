package com.trade.dao;

import com.trade.dao.base.BaseDAO;
import com.trade.bean.BargainRecord;
import java.util.List;

public interface BargainRecordDAO extends BaseDAO<BargainRecord> {
    // 根据商品id查询所有议价记录
    List<BargainRecord> selectByGid(Integer gid);
}