import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';

@Injectable()
export class LJPDMXListFrmControllerService {
  constructor(private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }
  /**
   * 保存点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick(): any {
    //主表id是上一个页面跳转过来携带的id
    //获取已盘点进度条数
    //调用系统保存方法
    this.commandService.execute("Save1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'updatepdprocess';//修改盘点进度
      const processNumsumarr = this.frameContext.appContext.componentManager.get(['LJPDMXList-s4s3-component_ljpdmxlist_data-grid-component', 'dataGrid']).data;
      const processNum = processNumsumarr.filter(val => { return val['momNumber'] != 0 })
      const body = {//this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component")
        mainId: this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component").uiState['id'],
        processNum: processNum.length,
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById("").subscribe(() => {
          // this.messageService.info("报工成功!");
          this.commandService.execute("rootviewmodelClose1")//关闭页面
        })
      })
    });
  }

  /**
   * 组件初始化事件
   * @remarks 
   * @returns 
   */
  componentOnInit(): any {
    console.log(66666)
    //LJPDMXList-s4s3-component_ljpdmxlist_root-component
    let mainid = this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component").uiState['id'];
    this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component").uiState['mainid'] = mainid;
    this.commandService.execute("Load1","LJPDMXList-s4s3-component_ljpdmxlist_root-component")

  }

  /**
   * 结束盘点点击事件
   * @remarks 
   * @returns 
   */
  toolBarItemClick2(): any {
    console.log(123)
    let alldata = this.frameContext.appContext.componentManager.get(['LJPDMXList-s4s3-component_ljpdmxlist_data-grid-component', 'dataGrid']).data;
    const reportOverflow = alldata.filter(val => {return val.momYKNumber > 0}).map(item=>{return item.id});//盘点明细报溢ids
    const reportingLosses = alldata.filter(val => {return val.momYKNumber < 0}).map(item=>{return item.id});//盘点明细报损ids
    const wclIds = alldata.filter(val => {return val.momNumber == 0}).map(item=>{return item.id});//未填写数量的ids ==0
    //调用系统保存方法
    this.commandService.execute("Save1").subscribe(() => {
      const repository = this.frameContext.repository as BefRepository<any>;
      const requestInfo = repository.restService.buildRequestInfo();
      //此处actionUri为报销单列表Eapi中稽核动作URI尾部字段
      const actionUri = 'endinventory';//结束盘点
      const body = {//this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component")
        mainId:this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component").uiState['id'],
        reportOverflow:reportOverflow,//盘点明细报溢ids
        reportingLosses:reportingLosses,//盘点明细报损ids
        wclIds:wclIds,//未填写数量的ids
        requestInfo: requestInfo
      }
      const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
      action$.subscribe(() => {
        this.frameContext.repository.updateById("").subscribe(() => {
          this.messageService.info("盘点完成!");
          this.commandService.execute("rootviewmodelClose1")//关闭页面
        })
      })
    });
  }

  /**
   * 编辑点击事件3
   * @remarks 
   * @returns 
   */
  toolBarItemClick3(): any {
  //判断主表的盘点状态
  let flag=this.frameContext.appContext.frameContextManager.getFrameContextById("LJPDMXList-s4s3-component_ljpdmxlist_root-component").uiState['momInventoryState'];
  if(flag==2){
    return this.messageService.error("已盘点的数据不能编辑!")
  }else{
    this.commandService.execute("Edit1","LJPDMXList-s4s3-component_ljpdmxlist_root-component")
  }
  }
}
