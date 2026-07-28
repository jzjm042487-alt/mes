import { Injectable } from '@angular/core';
import { FormMessageService, BeActionService, FormLoadingService, CommandService } from '@farris/command-services';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { of } from 'rxjs';
import { Repository, BindingData, CommandContext, FrameContext, AppContext, BindingList } from '@farris/devkit';
@Injectable()
export class PCSJWHFrmControllerService {
  constructor(
    private frameContext: FrameContext,
    private beActionService: BeActionService,
    private commandService: CommandService,
    private messageService: FormMessageService,
    private appContext: AppContext) { }

  /**
   * 部件类型帮助前事件
   * @remarks 
   * @returns 
   */
  momPartTypeMomPartTypeMomPartTypeLookupPicking(gcId): any {
    const data = { gcId: gcId ? gcId : "" };
    return of({ showDialog: true, data: data });

  }

  /**
   * 开始工序帮助前事件
   * @remarks 
   * @returns 
   */
  momStartProcessMomStartProcessMomProcessNameLookupPicking(gcId): any {
    const data = { gcId: gcId ? gcId : "" };
    return of({ showDialog: true, data: data });
  }

  /**
   * 结束工序帮助前事件
   * @remarks 
   * @returns 
   */
  momEndProcessMomEndProcessMomProcessNameLookupPicking(gcId): any {
    const data = { gcId: gcId ? gcId : "" };
    return of({ showDialog: true, data: data });

  }

  /**
   * 材质帮助前事件
   * @remarks 
   * @returns 
   */
  momMaterialMomMaterialMomMaterialQualityLookupPicking(gcId): any {
    const data = { gcId: gcId ? gcId : "" };
    return of({ showDialog: true, data: data });

  }

  /**
   * 所属工厂绑定字段值变化后事件
   * @remarks 
   * @returns 
   */
  momWorkShopIdMomWorkShopIdMomFactoryNameFieldValueChanged(): any {
    //清除部件类型，开始结束工序
    this.frameContext.bindingData.setValue(['momPartType', 'momPartType'], null, true, true)//部件类型id
    this.frameContext.bindingData.setValue(['momPartType', 'momPartType_MomPartType'], null, true, true)//部件类型name
    this.frameContext.bindingData.setValue(['momStartProcess', 'momStartProcess'], null, true, true)//开始工序id  momStartProcess_MomStartProcess_MomProcessName
    this.frameContext.bindingData.setValue(['momStartProcess', 'momStartProcess_MomProcessName'], null, true, true)
    this.frameContext.bindingData.setValue(['momEndProcess', 'momEndProcess'], null, true, true)//结束工序id
    this.frameContext.bindingData.setValue(['momEndProcess', 'momEndProcess_MomProcessName'], null, true, true)

    /**
* 批量删除子级
* @param fPath 路径
* @param ids 子集id集合
*/
    const repository = this.frameContext.repository as BefRepository<any>;
    // 清空子表
    let id = this.frameContext.bindingData['id'];
    // console.log("55555")

    let childData = Array.from(this.frameContext.appContext.frameContextManager
      .getFrameContextById("PCSJWH-kpgf-component_pcsjwh_dgmomglsympcjcsjwhmx-component").bindingData['dgmomglsympcjcsjwhmxs']);//PCSJWH-kpgf-component_pcsjwh_dgmomglsympcjcsjwhmx-component
    let childIds = childData.map(item => {
      return item['id']
    });
    // console.log("55555", childData, childIds)

    //如果子表有数据再删除
    if (childIds.length > 0) {
      repository.batchRemoveByPath('/' + id + '/dgmomglsympcjcsjwhmxs', childIds.toString()).subscribe()
    }

  }

}
