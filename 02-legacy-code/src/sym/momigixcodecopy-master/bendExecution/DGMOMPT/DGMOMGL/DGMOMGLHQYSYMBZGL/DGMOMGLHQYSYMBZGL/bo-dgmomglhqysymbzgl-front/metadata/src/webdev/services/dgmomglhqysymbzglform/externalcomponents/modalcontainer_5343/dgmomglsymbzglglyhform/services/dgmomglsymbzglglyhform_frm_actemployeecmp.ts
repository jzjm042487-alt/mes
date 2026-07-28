import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BeActionService, FormLoadingService, ListDataService } from '@farris/command-services';

@Injectable()
export class DGMOMGLSYMBZGLGLYHFormFrmActEmployeeCmpService {
  constructor(
    private frameContext: FrameContext,
    private formLoadingService: FormLoadingService,
    private listDataService: ListDataService
  ) { }
  /**
   * 右侧回显
   * @remarks 
   * @returns 
   */
  initSelectids() {

    //穿梭框已选择项赋值，之前选择的显示在右侧
    //获取当前已选择的人员的id(因为活动参与为子表，获取方式如下) 
    //备注：toJSON().map(item => item.字段编号) 可以拿到多行数据对应指定字段的数组形式，
    //获取的结果如下：?["6d620b53-ca08-4c3a-9fd6-8a41b696e4ec", "a9aca26b-0303-4463-bdaa-1568fd4d1213"]
    var actEmployees = this.frameContext.appContext.getFrameContext("root-component").bindingData["aboutUserss"]
    //console.log("bindingData", this.frameContext.appContext.getFrameContext("root-component").bindingData["aboutUserss"]["innerList"]["_tail"]["array"])
    var arrMy = this.frameContext.appContext.getFrameContext("root-component").bindingData["aboutUserss"]["innerList"]["_tail"]["array"]
    arrMy = arrMy.map(item => item._momEmployeeID_.momEmployeeID)
    //console.log("数组", arrMy)
    //将获取到的已选择的人员id 赋值给穿梭框组件的绑定变量ids
    this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMBZGLGLYHForm-swr5-component_dgmomglsymbzglglyhform_multi-select-component").uiState['employeeIds'] = arrMy;
    // //console.log(26, this.frameContext.appContext.frameContextManager)
    //扩展另一种场景:如果是获取是主列表，获取列表上的所有行的指定字段值的集合方式如下：
    //   const a = this.frameContext.appContext.frameContextManager.getFrameContextById("所获取数据所在的frameID").bindingData.list
    //   if (a.length > 0) {
    //       const listids = this.frameContext.appContext.frameContextManager.getFrameContextById("所获取数据所在的frameID").repository.entityCollection.toJSON().map(item => item.id);
    //       this.frameContext.appContext.frameContextManager.getFrameContextById("穿梭框组件ID").uiState['ids'] = listids;
    //   }
  }

}
