import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class BGSPListFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 报告查看事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(fornname, gh, bjh, ljth): any {
    console.log("fornname", fornname, gh, bjh, ljth)
    //先用表单名称获取到url

    //调用系统保存方法
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'getreporturl';
    const body = {
      formName: fornname,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe((res) => {
      // console.log("resurl", res)
      if (res.returnValue) {
        let urlinfo = `${res.returnValue}&GH=${gh}&BH=${bjh}X&LH=${ljth}`
        const newTab = window.open(urlinfo, '_blank');
        // 检查是否被浏览器拦截
        if (!newTab || newTab.closed || typeof newTab.closed === 'undefined') {
          alert('弹出窗口被拦截！请允许弹出窗口或手动复制链接。');
          // 备用方案：直接跳转（当前页）
          window.location.href = urlinfo;
        }
      }
    })
  }

}