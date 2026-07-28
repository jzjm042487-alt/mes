import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class GSTZLISTFrmControllerService {
  constructor(
    private frameContext: FrameContext, 
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * xxxx
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    
  }

  /**
   * 删除点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //删除未审核的数据
    let seldata=this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid'])["checkedRows"];
    let flag=seldata.some(item=>{
      // console.log("123456item",item)
      return item['data']['momAuditStatus']!=0
    })
    if(seldata.length==0){
      return this.messageService.error("请选择要删除的数据!")
    }
    if(flag){
      return this.messageService.error("只能删除未审核的数据!")
    }else{
// console.log("888",seldata,"flag",flag)
        this.commandService.execute("rootviewmodelRemoveRows1","root-component")
    }
  }
}