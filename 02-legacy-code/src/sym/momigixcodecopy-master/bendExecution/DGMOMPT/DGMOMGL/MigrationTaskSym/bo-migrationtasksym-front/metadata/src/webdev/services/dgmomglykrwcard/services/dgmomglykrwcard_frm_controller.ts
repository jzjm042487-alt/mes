import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { of } from 'rxjs';


@Injectable()
export class DGMOMGLYKRWCardFrmControllerService {
  // public voVariableService:VoVariableService;
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService,
  ) { }

  //   /**
  //  * 批量选择货位
  //  * @remarks 
  //  * @returns 
  //  */
  //   goodspozition() {
  //     console.log("批量选择货位")
  //     //批量赋值同一个字段子表
  //     //获取当前表格的所有字段
  //     let selectrow = this.frameContext.appContext.componentManager.get(['dgmomglykrwmx-component', 'dataGrid_dgmomglykrwmx']).checkedRows
  //     selectrow.forEach((item, index) => { console.log(item.data.momlnventory.momlnventory_MomMaterialId_MomQuantity), item.data.momlnventory.momlnventory_MomMaterialId_MomQuantity = null, console.log(item.data.momlnventory.momlnventory_MomMaterialId_MomQuantity) })
  //     this.commandService.execute("dgmomglykrwmxcomponentviewmodelrefresh1", "dgmomglykrwmx-component")

  //   }
  /**
* 申请人赋值
* @remarks 
* @returns 
*/
  uservalue() {
    //获取当前的登录人
    const user = (window as any).gspframeworkService.common.userInfos.get().name
    console.log(user)
  }
  /**
   * 检验编码帮助前事件
   * @remarks 
   * @returns 
   */
  momBasicDataMomBasicDataMomInspectionCodeLookupPicking(materialcode): any {
    //传物料编码到vo变量
    console.log("materialcode", materialcode)
    //获取VO变量
    let materialcodeVO = this.frameContext.viewModel.uiState['materialcode'];
    console.log("物料编码", materialcodeVO)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("materialcode", materialcode);
  }


  /**
    * 自定义加载
    * @remarks 
    * @returns 
    */
  myloadinit() {
    // console.log("自定义初始化",this.frameContext.appContext.frameContextManager)
    //调用系统保存方法
    this.commandService.execute("Load1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'getckdata';
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((response) => {
        if (response.returnValue) {
          this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId'], response.returnValue[0].id, true, true)
          this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_ID'], response.returnValue[0].id, true, true)
          this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_basic-form-component").bindingData.setValue(['momWarehouseId', 'momWarehouseId_MomWarehouseName'], response.returnValue[0].momWarehouseName, true, true)
        }
      })
    });

  }
  /**
    * 自定义保存
    * @remarks 
    * @returns 
    */
  mysave(ckid, mainid, scfs): any {
    // console.log("仓库id,库区id", ckid);
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    // 
    //获取ids
    let itailarrayds = this.frameContext.bindingData['dgmomglykrwmxs'].innerList._tail.array;
    let idsarr = itailarrayds.map(val => {
      return val.id
    });
    let kqids = itailarrayds.map(val => {
      return val.momReservoirAreaMoveOn.momReservoirAreaMoveOn;
    });

    // console.log("idsarr", idsarr, "kqids", kqids);
    //遍历所有的data
    let arr1res = itailarrayds.some(val => {
      return (val.momGoodsAllocationMoveOn.momGoodsAllocationMoveOn_MomGoodsAllocation ==
        val.momGoodsAllocationMoveOut.momGoodsAllocationMoveOut_MomGoodsAllocation && val.momReservoirAreaMoveOn.momReservoirAreaMoveOn_MomReservoirAreaName == val.momReservoirAreaMoveOut.momReservoirAreaMoveOut_MomReservoirAreaName)
    });//对比货位和库位是否有相等的，返回为true就return
    let arr2res = itailarrayds.some(val => {
      return val.momlnventory.momlnventory_MomPhysicallnventory < val.momNumber
    })
    if (ckid && kqids) {

      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri2 = 'checkhjstatus';
      const body2 = {
        ckId: ckid,
        kqId: kqids,
        requestInfo: requestInfo
      }
      const action$2 = this.beActionService.invokeAction(actionUri2, 'PUT', null, null, body2);
      action$2.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          if (arr1res) {
            return this.messageService.info("库区货位相同无移库操作！")
          }
          else if (arr2res) { return this.messageService.info("移库数量不能大于实物库存!") }
          else {
            //调用系统保存方法
            this.commandService.execute("Save1").subscribe(() => {
              /////////////////////
              ////
              let sonarrsobj = this.frameContext.bindingData['dgmomglykrwmxs'].innerList._tail.array.map(val => {
                return {
                  'hbmxid': val.momhbjhmxId,
                  'childid': val.id
                }
              })
              if (scfs == 1) {//生成方式:自动生成

                const actionUri3 = 'updatehbjhstate';
                const body3 = {
                  datas: sonarrsobj,
                  mainId: mainid,
                  requestInfo: requestInfo
                }
                const action3$ = this.beActionService.invokeAction(actionUri3, 'PUT', null, null, body3);
                action3$.subscribe(() => {
                  this.frameContext.repository.updateById('').subscribe(() => {

                  })
                })
              }
              //////////////////////////
              //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
              const actionUri = 'updatemomlnventory';
              const body = {
                migrationTaskIds: idsarr,
                requestInfo: requestInfo
              }
              const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
              action$.subscribe(() => {
                this.frameContext.repository.updateById('').subscribe(() => {
                  this.messageService.info("保存成功!");
                  //调用关闭窗口
                  this.commandService.execute("rootviewmodelClose1")
                  //调用主表的刷新
                  this.commandService.execute("rootviewmodelFilter1", "root-component")
                })
              })
            });
          }
        })
      })
    }


  }


  /**
   * 批量选择货位点击事件
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick(): any {
    console.log("批量选择货位")
    //货位名称和货位id进行遍历赋值给子表的data
  }

  /**
   * 移入货位帮助帮助后事件
   * @remarks 
   * @returns 
   */
  momEmployeeldMomEmployeeldCodeLookupPicked(): any {
    //拿到帮助的值
    console.log("帮助后事件")//UiState
    //遍历data子表赋值(id)
  }

  /**
   * 检验编码面板显示前事件
   * @remarks 
   * @returns 
   */
  momlnventoryMomlnventoryMomMaterialIdMomInspectionCodeBeforeShow(ckid, status, materialId): any {
    console.log(ckid, status, materialId);
    //赋值变量
    //获取VO变量
    let ckidcodeVO = this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_root-component").viewModel.uiState['ckId'];
    // console.log("检验编码", ckidcodeVO)
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("ckId", ckid);
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("status", status);
    this.frameContext.getVirtualRootFrameContext().uiState.setPropertyValue("materialId", materialId);
    console.log("检验编码", ckidcodeVO)

  }

  /**
   * 新增点击事件2
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick2(scfs): any {
    console.log("scfs", scfs)
    //判断主表卡片的生成方式
    if (scfs == 1) {
      this.messageService.error("自动生成的数据不可以进行新增!")
    } else {
      this.commandService.execute("dgmomglykrwmxAddItem1", "DGMOMGLYKRWCard-uvlr-component_dgmomglykrwcard_dgmomglykrwmx-component")
    }
  }

  /**
   * 仓库名称绑定字段值变化前事件
   * @remarks 
   * @returns 
   */
  momWarehouseIdMomWarehouseIdMomWarehouseNameFieldValueChanging(userid): any {
    console.log("userid",userid)
     const data = { userid: userid ? userid : "" };
        return of({ data: data });
  }

  /**
   * 移入货位面板显示前事件
   * @remarks 
   * @returns 
   */
  momGoodsAllocationMoveOnMomGoodsAllocationMoveOnMomGoodsAllocationBeforeShow(ckid): any {
     console.log("ckid",ckid)
     const data = { ckid: ckid ? ckid : "" };
        return of({ data: data });
  }
}