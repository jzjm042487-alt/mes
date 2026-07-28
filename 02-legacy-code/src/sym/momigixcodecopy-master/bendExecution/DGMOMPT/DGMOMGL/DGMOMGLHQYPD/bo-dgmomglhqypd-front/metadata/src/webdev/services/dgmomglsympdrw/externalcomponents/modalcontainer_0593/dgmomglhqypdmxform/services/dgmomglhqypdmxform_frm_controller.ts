import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';

@Injectable()
export class DGMOMGLHQYPDMXFormFrmControllerService {
  constructor(private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService) { }

  /**
   * 自定义保存事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(mainId): any {
    //console.log("主表id========" + mainId)

    //savepddata
    // this.commandService.execute("Save1", "DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_root-component").subscribe(() => {
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    // const actionUri = 'updatestate';//更新主表状态
    const actionUri1 = 'savepddata';//保存
    const body = {
      mainId: mainId,
      requestInfo: requestInfo
    }
    let childDatas = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_data-grid-component").bindingData.list)

    const datas = childDatas.map(item => {
      // console.log(6666, item)
      return {
        childId: item['id'],//子表Id
        kcmxId: item['momInventoryDetailsId']['momInventoryDetailsId'],//库存明细Id
        momInventoryNumber: item['momInventoryNumber'].toFixed(2),//盘点数量
        profitLossFigures: item['profitLossFigures'].toFixed(2),//盈亏数
        momPhysicalInventory:item['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'].toFixed(2), //实物库存//momInventoryDetailsId_MomInventoryDetailsId_MomPhysicallnventory_dbfa488b_3mvk
        momEmployeeId: item['momEmployeeId']['momEmployeeId'],//操作人
      }
    })

    const body2 = {
      mainId: mainId,
      datas: datas,
      requestInfo: requestInfo
    }
    // console.log('body2', body2)
    const action$1 = this.beActionService.invokeAction(actionUri1, 'PUT', null, null, body2);
    action$1.subscribe(() => {
      this.frameContext.repository.updateById('').subscribe(() => {
        this.messageService.info("保存成功!");
        // const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的

        // action$.subscribe(() => {
        //   this.frameContext.repository.updateById('').subscribe(() => {
        //     this.messageService.info("盘点成功!");
        //     this.commandService.execute("Load1", "root-component")//调用主表刷新 组件通讯调用了的
        //     // this.commandService.execute("rootviewmodelClose1", "DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_data-grid-component")//调用当前页面的关闭
        //   })
        // })
      })
    })

    // })
  }

  /**自定义加载列表数据
   * 
   */
  initload() {
    // console.log(9999999)
    // 独立加载为false//
    let uistate = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_root-component").uiState;
    let pandianstate = uistate['pandianstate'];//主表传过来的
    uistate['mainpandianstate'] = pandianstate == 2 ? false : true;
    //this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("mainpandianstate", pandianstate);
    // this.frameContext.viewModel.uiState['mainpandianstate'] = pandianstate;
    // console.log("pandianstate,", pandianstate)
    //调用当前页面刷新
    this.commandService.execute("Load1", "DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_root-component").subscribe(() => {
      //所有的盘点数量的值都是库存数量
      let childData = Array.from(this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_data-grid-component").bindingData.list)
      for (let i = 0; i < childData.length; i++) {
        //针对盘点数量本身没有值才赋值
        if(childData[i]['momInventoryNumber']==0){
//console.log('所有的盘点数量的值都是库存数量')
        childData[i]['momInventoryNumber'] = childData[i]['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'];//盘点数量==库存数量
        childData[i]['profitLossFigures'] = childData[i]['momInventoryNumber'] - childData[i]['momInventoryDetailsId']['momInventoryDetailsId_MomPhysicallnventory'];//盈亏数量=盘点数量-库存数量
        }
        
      }
    })


  }

  /**
   * 按钮点击事件2
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    //console.log(666666)
  }

  /**
   * 盘点数量绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momInventoryNumberFieldValueChanged(pdsl, swkc): any {
    // console.log(pdsl,swkc)
    // this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLHQYPDMXForm-kr2r-component_dgmomglhqypdmxform_data-grid-component").bindingData.setValue(['profitLossFigures'], Number(pdsl) - Number(swkc), true, true);
  }

  /**
   * 666点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(): any {
    console.log(9999)
  }
}
