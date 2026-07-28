import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, CommandService } from '@farris/command-services';
import { Repository, FrameContext, BindingData } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { format } from 'date-fns';
import { tap } from 'rxjs/operators';

@Injectable()
export class DGMOMGLSYMHJGLFrmControllerService {
  constructor(
    private messageService: FormMessageService,
    private frameContext: FrameContext,
    private commandService: CommandService,
    private beActionService: BeActionService

  ) { }

  /**
   * 表格行切换事件
   * @remarks 
   * @returns 
   */
  dataGridOnSelectionChange(momWarehouseId): any {
    // //console.log(momWarehouseId);


  }

  /**mydel
   * 
   */
  mydel(){
    const arrlen =  this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData.list['innerList']._tail;
    if(arrlen){
       return this.messageService.error("库存明细已有数据,无法进行检修!")
    }else{
      this.commandService.execute("RemoveRows1")
    }
  }

  /**
   * 检修点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //console.log(2323)
    //获取选中行的ids
    let selectrow = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    let ids = selectrow.map(val => {
      return val.data.id
    });
    const arrlen =  this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData.list['innerList']._tail;
    if (selectrow.length < 1) {
      this.messageService.info("请选择数据后操作！")
    }else if(arrlen){// && arrlen.array.length>0
      return this.messageService.error("库存明细已有数据,无法进行检修!")
    }else{
      //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'overhaul';
      const body = {
        ids: ids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("检修成功!");
          this.commandService.execute("Load1")
        })
      })
    }
  }

  /**
   * 开始烘焙点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(status): any {
    //库存明细列表长度为空且主表的烘焙状态是空闲中不可以进行烘焙
    //console.log(66,status);
    let ckmxarr=this.frameContext.appContext.frameContextManager.getFrameContextById("DGMOMGLSYMKCMX-4u5x-component_dgmomglsymkcmx_data-grid-component").bindingData.list['innerList']._tail;
  if(ckmxarr && ckmxarr.array.length>0 && status =='0'){
    //调用弹窗4
    this.commandService.execute("rootviewmodelopenDialog4")
  }else if(ckmxarr==undefined && status =='0'){
    this.messageService.error("库存明细没有数据,不可以开始烘焙!")
  }
  }
    /**
   * 原开始烘焙点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClickstart(): any {
    //开始烘焙 flag--0  完成烘焙---1
    //console.log("原开始烘焙点击事件")
    let flag = 0;
    //获取选中行的ids
    let selectrow = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    let hjids = selectrow.map(val => {
      return val.data.id
    });
    //主表库区ids
    let ids = selectrow.map(val => {
      return val.data.momReservoirAreaId.momReservoirAreaId
    })
    //主表仓库ids
    let momWarehouseIds = selectrow.map(val => {
      return val.data.momWarehouseId.momWarehouseId
    });
    //调用构件

    if (selectrow.length < 1) {
      this.messageService.info("请选择数据后操作！")
    }
    else {
      //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'startcompletebakingtime';
      const body = {
        ids: ids,
        flag: flag,
        momWarehouseIds: momWarehouseIds,
        hjids: hjids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("开始烘焙成功!");
          this.commandService.execute("Load1")

        })
      })
    }
  }

  /**
   * 完成烘焙点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(): any {
    //console.log(2323)
    let flag = 1;
    //获取选中行的ids
    let selectrow = this.frameContext.appContext.componentManager.get(['data-grid-component', 'dataGrid']).checkedRows;
    let hjids = selectrow.map(val => {
      return val.data.id
    });
    //主表库区ids
    let ids = selectrow.map(val => {
      return val.data.momReservoirAreaId.momReservoirAreaId
    })
    //主表仓库ids
    let momWarehouseIds = selectrow.map(val => {
      return val.data.momWarehouseId.momWarehouseId
    });
    //调用构件

    if (selectrow.length < 1) {
      this.messageService.info("请选择数据后操作！")
    } else {
      //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'startcompletebakingtime';
      const body = {
        ids: ids,
        flag: flag,
        momWarehouseIds: momWarehouseIds,
        hjids: hjids,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("完成烘焙成功!");
          this.commandService.execute("Load1")

        })
      })
    }
  }


  /**
   * 暂停烘焙点击事件4
   * @remarks 
   * @returns 
   */
  toolBarItemClick4(mainIds): any {
    //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'pausebaking';
      const body = {
        mainIds: mainIds,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("暂停烘焙成功!");
          this.commandService.execute("Load1")
        })
      })
  }
  /**
   * 继续烘焙点击事件5
   * @remarks 
   * @returns 
   */
  toolBarItemClick5(mainIds): any {
    //调用后端构件
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'pausebaking';
      const body = {
        mainIds: mainIds,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById('').subscribe(() => {
          this.messageService.info("继续烘焙成功!");
          this.commandService.execute("Load1")
        })
      })
  }
}
