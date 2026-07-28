import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { of } from 'rxjs';

@Injectable()
export class LJPDRWWHFrmControllerService {
  constructor(private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 自定义保存事件
   * @remarks 
   * @returns 
   */
  buttonClick(pdCode, ckId, kqId, hwId, partId, ryId, mainId): any {
    //获取主表页面选中的数据
    // const id = this.frameContext.viewModel.uiState['id'];//主表id
    // const copyid = this.frameContext.bindingData['id'];//页面生成的id
    console.log("6666")
    //调用后端复制的eapi接口
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'savepdtask';
    const body = {
      pdCode: pdCode,
      ckId: ckId,
      kqId: kqId,
      hwId: hwId,
      partId: partId,
      ryId: ryId,
      mainId: mainId,
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe((res) => {
      // console.log(5555,res)
        this.frameContext.repository.updateById("").subscribe(() => {
          if(res.message[0]){
            this.messageService.info(res.message[0].message)
          }
          this.commandService.execute("rootviewmodelClose1").subscribe(()=>{
             this.commandService.execute("Filter1")
          })
        })
      })
  }


  /**
   * 库区名称面板显示前事件
   * @remarks 
   * @returns 
   */
  momReservoirAreaMomReservoirAreaMomReservoirAreaNameBeforeShow(ckId): any {
     console.log(ckId)
    const data = { ckId: ckId ? ckId : ""};
    return of({ showDialog: true, data: data });
  }

  /**
   * 货位面板显示前事件
   * @remarks 
   * @returns 
   */
  momGoodsAllocationMomGoodsAllocationMomGoodsAllocationBeforeShow(ckId, kqId): any {
    console.log(ckId, kqId)
    const data = { ckId: ckId ? ckId : "", kqId: kqId ? kqId : "" };
    return of({ showDialog: true, data: data });
  }

  /**
   * 零件面板显示前事件
   * @remarks 
   * @returns 
   */
  momPartIdBeforeShow(ckId, kqId,hwId): any {{
    console.log(ckId, kqId,hwId)
    const data = { ckId: ckId ? ckId : "", kqId: kqId ? kqId : "",hwId:hwId?hwId:"" };
    return of({ showDialog: true, data: data });
  }
  }
}
