package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.vo;

import lombok.Data;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.entity.Process;
/**
 * @author LJ
 * @date 2023/10/9$
 * @see
 */

public class ProcessVo {
    private Process process;
    private Integer currentPage;//当前页
    private Integer pageSize;//展示数量

    public Process getProcess() {
        return process;
    }

    public void setProcess(Process process) {
        this.process = process;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
}
