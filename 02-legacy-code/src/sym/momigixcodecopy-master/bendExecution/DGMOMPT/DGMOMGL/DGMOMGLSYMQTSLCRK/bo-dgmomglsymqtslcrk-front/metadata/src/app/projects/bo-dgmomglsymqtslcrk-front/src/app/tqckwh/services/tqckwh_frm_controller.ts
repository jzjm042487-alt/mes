import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { of } from 'rxjs';
@Injectable()
export class TQCKWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
    *初始化默认仓库
    * @remarks 
    * @returns 
    */
  myload1() {
    // console.log(66666666666666)
    this.commandService.execute("Load1", "TQCKWH-kxr6-component_tqckwh_root-component").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'getdefaultckinfo';//默认仓库
      // const actionUri2 = 'getteamgroupinfo';//默认班组
      // const actionUri3 = 'getdefaultlogininfo';//默认登录人
      const body = {
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe((res) => {
        // console.log("零件库",res)
        let resdata = res.returnValue.sort((a, b) => {
          // 如果a的momWarehouseName是"零件库"，则a排在前面  
          if (a.momWarehouseName === "零件库") return -1;
          // 如果b的momWarehouseName是"零件库"，则b排在前面（但因为我们已经处理了a，所以这里实际上不会执行）  
          if (b.momWarehouseName === "零件库") return 1;
          // 如果两者都不是"零件库"，则保持原顺序（或者你可以根据其他条件排序）  
          return 0;
        });
        this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momWarehouse', 'momWarehouse'], resdata[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momWarehouse', 'momWarehouse_momWarehouse'], resdata[0].id, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momWarehouse', 'momWarehouse_MomWarehouseName'], resdata[0].momWarehouseName, true, true);
        this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momDocumentType'], "8", true, true);//单据类型

      })
      // let _this=this;
      //       setTimeout(() => {
      //获取默认班组
      // const action2$ = this.beActionService.invokeAction(actionUri2, 'PUT', null, null, body);
      // action2$.subscribe((res) => {
      //   // this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momAssignmentGroup'], res.returnValue[0].momTeamName, true, true);
      //   // this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momHandledBy'], '14d19dd1-4b55-4632-a315-800512ec4a73', true, true);
      //   // this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momWarehouse', 'momWarehouse_MomWarehouseName'], res.returnValue[0].momTeamName, true, true);
      // })

      // //获取默认登录人
      // const action3$ = this.beActionService.invokeAction(actionUri3, 'PUT', null, null, body);
      // action3$.subscribe((res) => {
      //   console.log("默认申请人登录人", res)
      //   this.frameContext.appContext.frameContextManager.getFrameContextById("TQCKWH-kxr6-component_tqckwh_basic-form-component").bindingData.setValue(['momApplicant'], res.returnValue['userName'], true, true);
      // })
      const iscopy = this.frameContext.viewModel.uiState['iscopy'];//主表iscopyflag
      if (iscopy == '0') {
        const data = { iscopy: iscopy == '0' ? '0' : "1" };
        return of({ showDialog: true, data: data });
      }
      // }, 1000)
    });
  }
  /**
    *自定义保存
    * @remarks 
    * @returns 
    */
  mysave(mainid, ckid, ckName, momApplicant, bzId, notes, djsj, djlx) {
    console.log("123", djsj, djlx)

    if (!ckid || !djsj || !momApplicant || !djlx) { return this.messageService.error("请完成所有带*的必填内容项!") } else {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      let allmxdata = this.frameContext.appContext.componentManager.get(['TQCKWH-kxr6-component_tqckwh_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).data;
      let mxsonarr = allmxdata.map(item => {
        return {
          "ID": item.id,
          "MomMaterialId": item['momMaterialId']['momMaterialId'],//物料ID
          "MomQuantity": String(item['momQuantity']),//出入库数量
          "MomGoodsAllocation": item['momGoodsAllocation']['momGoodsAllocation'],////货位
          "MomReservoirArea": item['momReservoirArea']['momReservoirArea'],//库区
          "MomWorkOrderRemarks": item['momWorkOrderRemarks'],//备注
          "MomReservoirAreaName": item['momReservoirArea']['momReservoirArea_MomReservoirAreaName'],//库区名称
          "MomGoodsAllocationName": item['momGoodsAllocation']['momGoodsAllocation_MomGoodsAllocation'],//货位名称
          "MomInspectionCode": item['momInspectionCode'],//检验编码
          "MomPeriodValidity": item['momPeriodValidity'],//有效期
          "MomIsGrant": item['momMaterialId']['MomMaterialName'] == "焊丝" ? "1" : "0",//是否可下发-焊条、焊剂:0 焊丝:1//判断物料名称
          "MomIsSpecialUse": item['momIsSpecialUse'],//是否专用(0:否，1:是)
          "MomBakingCount": String(item['momBakingCount']),//烘焙次数
          "MomComponentDrawing": item['momComponentDrawing'],//部件号
          "MomJobNumber": item['momJobNumber'],//工号
          "kcMxId": item['momOutboundId'],//库存明细id
        }
      });
      let data = {
        "ID": mainid,//生成的主表ID
        // "code": code,//单据编码
        "ckId": ckid,//仓库ID
        "ckName": ckName,//仓库名称
        "employeeId": momApplicant,//经手人其实是申请人
        "bzId": bzId,//班组ID
        "momDocumentStatus": "1",//单据状态//保存传1 存草稿0 红冲是2
        "type": djlx,//'8',//单据类型//8是出库
        "notes": notes,//备注
        "childEntityList": mxsonarr,
        "docTime": djsj,//单据时间
      };
      // console.log("data", data)
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'savedata';
      const actionUri2 = 'updatehjstatus';//保存后判断并更新烘机状态
      const body = {
        data: data,
        requestInfo: requestInfo
      }
      let momQuantityflag = allmxdata.some(val => { return val.momQuantity == 0 })
      let momPhysicallnventoryflag = allmxdata.some(val => { return Number(val.momQuantity) > Number(val.momBy1) })
      console.log('momPhysicallnventoryflag', momPhysicallnventoryflag)
      if (momQuantityflag) {
        return this.messageService.error("出库数量不能为0!")
      } if (momPhysicallnventoryflag) {
        return this.messageService.error("出库数量不能大于实物库存!")
      } else {
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        const action$2 = this.beActionService.invokeAction(actionUri2, 'PUT', null, null, {
          id: mainid,
          requestInfo: requestInfo
        });
        action$.subscribe(() => {
          // this.frameContext.repository.updateById("").subscribe(() => {

          //   this.commandService.execute("rootviewmodelClose1").subscribe(() => {
          //     this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表得刷新
          //   })
          // })
          action$2.subscribe(() => {
            this.frameContext.repository.updateById("").subscribe(() => {

              this.commandService.execute("rootviewmodelClose1").subscribe(() => {
                this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表得刷新
              })
            })
          })
        })


      }
    }
  }

  /**
    *自定义存草稿
    * @remarks 
    * @returns 
    */
  cuncaogao(mainid, ckid, ckName, momApplicant, bzId, notes, djsj, djlx) {
    console.log("123")
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    let allmxdata = this.frameContext.appContext.componentManager.get(['TQCKWH-kxr6-component_tqckwh_ljslcrkmx-component', 'dataGrid_ljslcrkmx']).data;
    let mxsonarr = allmxdata.map(item => {
      return {
        "ID": item.id,
        "MomMaterialId": item['momMaterialId']['momMaterialId'],//物料ID
        "MomQuantity": String(item['momQuantity']),//出入库数量
        "MomGoodsAllocation": item['momGoodsAllocation']['momGoodsAllocation'],////货位
        "MomReservoirArea": item['momReservoirArea']['momReservoirArea'],//库区
        "MomWorkOrderRemarks": item['momWorkOrderRemarks'],//备注
        "MomReservoirAreaName": item['momReservoirArea']['momReservoirArea_MomReservoirAreaName'],//库区名称
        "MomGoodsAllocationName": item['momGoodsAllocation']['momGoodsAllocation_MomGoodsAllocation'],//货位名称
        "MomInspectionCode": item['momInspectionCode'],//检验编码
        "MomPeriodValidity": item['momPeriodValidity'],//有效期
        "MomIsGrant": item['momMaterialId']['MomMaterialName'] == "焊丝" ? "1" : "0",//是否可下发-焊条、焊剂:0 焊丝:1//判断物料名称
        "MomIsSpecialUse": item['momIsSpecialUse'],//是否专用(0:否，1:是)
        "MomBakingCount": String(item['momBakingCount']),//烘焙次数
        "MomComponentDrawing": item['momComponentDrawing'],//部件号
        "MomJobNumber": item['momJobNumber'],//工号
        "kcMxId": item['momOutboundId'],//库存明细id
      }
    });
    let data = {
      "ID": mainid,//生成的主表ID
      // "code": code,//单据编码
      "ckId": ckid,//仓库ID
      "ckName": ckName,//仓库名称
      "employeeId": momApplicant,//经手人其实是申请人
      "bzId": bzId,//班组ID
      "momDocumentStatus": "0",//单据状态//保存传1 存草稿0 红冲是2
      "type": djlx,//'8',//单据类型//8是出库
      "notes": notes,//备注
      "docTime": djsj,//单据时间
      "childEntityList": mxsonarr
    };
    let momQuantityflag = allmxdata.some(val => { return val.momQuantity == 0 })
    let momPhysicallnventoryflag = allmxdata.some(val => { return Number(val.momQuantity) > Number(val.momBy1) })
    console.log("data", data)
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'savedata';
    const body = {
      data: data,
      requestInfo: requestInfo
    }
    if (momQuantityflag) {
      return this.messageService.error("出库数量不能为0!")
    }
    if (momPhysicallnventoryflag) {
      return this.messageService.error("出库数量不能大于实物库存!")
    } else {
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById("").subscribe(() => {
          this.commandService.execute("rootviewmodelClose1").subscribe(() => {
            this.commandService.execute("rootviewmodelsearch1", "root-component")//调用主表得刷新

            // this.commandService.execute("Filter1", "root-component")//调用主表得刷新
          })
        })
      })
    }

  }
  /**
    复制
    * @remarks 
    * @returns 
    */
  copy() {
    //获取主表页面选中的数据
    const id = this.frameContext.viewModel.uiState['id'];//主表id
    const copyid = this.frameContext.bindingData['id'];//页面生成的id
    console.log("主表id和页面生成的id", id, copyid)
    //调用后端复制的eapi接口
    const repository = this.frameContext.repository as BefRepository<any>;
    const requestInfo = repository.restService.buildRequestInfo();
    //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
    const actionUri = 'rkcopydata';
    const body = {
      id: id,
      copyid: copyid,
      flag: "1",//入库0  出库1
      requestInfo: requestInfo
    }
    const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
    action$.subscribe((res) => {
    })
  }

  /**
     * 明细批量新增数据
     * @remarks 
     * @returns 
     */
  tableAdd() {
    //弹窗通过组件通讯赋值数组给了本页面的变量
    // var tableInfo = this.frameContext.appContext.frameContextManager.getFrameContextById("LJRKWH-z71z-component_ljrkwh_root-component").uiState['addlisttableinfo'];
    // var mainid = this.frameContext.bindingData["id"];//主表根id 卡片
    // // var mainid = this.frameContext.appContext.frameContextManager.getFrameContextById("root-component").bindingData['id'];//主表根id 卡片
    // // console.log("tableInfo", tableInfo)
    // let selids = tableInfo.map(item => {
    //   return item.id
    // });
    // //如果selids选中的id只要有一个在子表里就不可以添加
    // let nowarr = this.frameContext.appContext.componentManager.get(['LJRKWH-z71z-component_ljrkwh_dgmomljcrkmxsym-component', 'dataGrid_dgmomljcrkmxsym']).data;
    // let flag = nowarr.some((val, i) => {
    //   return val.momPartList.momPartList == selids[i]
    // })
    // // console.log("flag",flag)
    // var defaultValues = [];
    // const repository = this.frameContext.repository as BefRepository<any>;
    // //遍历赋值子表
    // tableInfo.forEach(item => {
    //   console.log(269, item)
    //   // let userName = item.momUserName;
    //   var list = {
    //     "momPartList": {
    //       "momPartList": item.data.id,
    //       "momPartList_CompName": item.data.partDrawingName,//momPartList_MomPartList_CompName
    //       "momPartList_CompCode": item.data.partDrawingCode,
    //       "momPartList_Drawing": item.data.partDrawingNumber,
    //       "momPartList_Mrl": item.data.momMaterial,
    //       "momPartList_PlmGuige": item.data.partSpecifications,
    //       "momPartList_RouteLine": item.data.processRouteLine,
    //       "momPartList_SsbjGuid": item.data.momBJGUID,
    //       "momPartList_SingleWeight": item.data.momWeight
    //     },
    //     "momNumber": item.data.partNumber,
    //     "momBJGUID": item.data.momBJGUID,//所属部件GUID
    //     "momMaterialCode": item.data.partDrawingCode//存零件编码
    //   }
    //   defaultValues.push(list);
    // })
    // if (flag) {
    //   this.messageService.error("不可添加相同零件数据!")
    // } else {
    //   return repository.batchAppendByPath("/" + mainid + "/dgmomljcrkmxsyms", defaultValues);//dgmomljcrkmxsym+s

    // }
  }

  /**
   * 按钮点击事件
   * @remarks 
   * @returns 
   */
  tabToolbarItemClick(): any {
    console.log(8888)
  }

  /**
   * 是否专用绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momIsSpecialUseFieldValueChanged(sfzy): any {
    console.log("sfzy", sfzy)
    if (sfzy == 0) {
      //==0就是否  否的时候清空工号部件号
      this.frameContext.bindingData.setValue(['ljslcrkmxs', 'momJobNumber'], "", true, true);
      this.frameContext.bindingData.setValue(['ljslcrkmxs', 'momComponentDrawing'], "", true, true);
    }
  }

  /**
   * 是否专用值变化事件
   * @remarks 
   * @returns 
   */
  momIsSpecialUseValueChanged(sfzy): any {
    console.log("sfzy", sfzy)
    if (sfzy == 1) {//值变化拿到的是上一个值
      //==0就是否  否的时候清空工号部件号
      this.frameContext.bindingData.setValue(['ljslcrkmxs', 'momJobNumber'], "", true, true);
      this.frameContext.bindingData.setValue(['ljslcrkmxs', 'momComponentDrawing'], "", true, true);
    }
  }


  /**
   * 申请人帮助前事件
   * @remarks 
   * @returns 
   */
  momApplicantLookupPicking(groupid, type): any {
    console.log(groupid)
    console.log("groupid", groupid, 'type', type)
    const data = { 'groupid': groupid ? groupid : "", 'type': type };
    return of({ showDialog: true, data: data })
  }



  /**
   * 物料名称绑定字段值变化前事件2
   * @remarks 
   * @returns 
   */
  momMaterialIdMomMaterialIdMomMaterialNameFieldValueChanging2(ckId): any {
    console.log("ckId", ckId)
    if (ckId) {
      const data = { 'ckId': ckId ? ckId : "" };
      return of({ showDialog: true, data: data })
    }
  }
}