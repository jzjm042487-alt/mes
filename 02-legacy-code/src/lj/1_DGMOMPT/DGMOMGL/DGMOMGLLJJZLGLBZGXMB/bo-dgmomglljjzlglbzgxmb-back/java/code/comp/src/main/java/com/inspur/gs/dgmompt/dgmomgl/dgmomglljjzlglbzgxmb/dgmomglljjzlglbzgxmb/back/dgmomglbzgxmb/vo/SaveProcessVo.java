package com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.vo;

import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.entity.Process;
import com.inspur.gs.dgmompt.dgmomgl.dgmomglljjzlglbzgxmb.dgmomglljjzlglbzgxmb.back.dgmomglbzgxmb.entity.ProcessDetail;
import lombok.Data;

import java.util.List;

/**
 * @author LJ
 * @date 2023/10/7$
 * @see
 */

public class SaveProcessVo {
    private Process process;
    private List<ProcessDetail> processDetails;

    public Process getProcess() {
        return process;
    }

    public void setProcess(Process process) {
        this.process = process;
    }

    public List<ProcessDetail> getProcessDetails() {
        return processDetails;
    }

    public void setProcessDetails(List<ProcessDetail> processDetails) {
        this.processDetails = processDetails;
    }
}
