import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
@Injectable()
export class MoveStoreWHFrmControllerService {
  constructor(private frameContext: FrameContext, private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 移入货位面板显示前事件
   * @remarks 
   * @returns 
   */
  momGoodsAllocationInMomGoodsAllocationInMomGoodsAllocationBeforeShow(): any {
    //路由接收货位库存页面传递过来的仓库id
    console.log("路由接收货位库存页面传递过来的仓库id")
    //存入自己的变量里
    let storeid = this.frameContext.appContext.componentManager.get(['SpaceInventory-w2am-component_spaceinventory_data-grid-component', 'dataGrid']).checkedRows[0].data.momWarehouseId.momWarehouseId;
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("momstoreid", storeid);//仓库id
  }

  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  buttonClick(id): any {
    //调用自带的保存
    //调用后端构件
    let oldid=this.frameContext.appContext.componentManager.get(['SpaceInventory-w2am-component_spaceinventory_data-grid-component', 'dataGrid']).checkedRows[0].data.id;
    //调用系统保存方法
    this.commandService.execute("rootviewmodelSaveAndClose1","MoveStoreWH-ayei-component_movestorewh_root-component").subscribe(() => {//, "SpaceInventory-w2am-component_spaceinventory_data-grid-component"//MoveStoreWH-ayei-component_movestorewh_root-component
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'follownewreport';//更新报表数据
      const body = {
        id: oldid,//原始id
        newId: id,//新id
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.commandService.execute("Load1", "root-component")//调用主表的加载
        //   this.frameContext.repository.updateById('').subscribe(() => {
        //     this.commandService.execute("Load1", "root-component")//调用主表的加载
        //   }
        //   )
      })
    });
  }
}
