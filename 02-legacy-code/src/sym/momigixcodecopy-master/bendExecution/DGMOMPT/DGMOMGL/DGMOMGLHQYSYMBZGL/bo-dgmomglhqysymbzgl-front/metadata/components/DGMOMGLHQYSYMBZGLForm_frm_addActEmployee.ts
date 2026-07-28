import { Injectable } from '@angular/core';
import { BeActionService ,FormLoadingService} from '@farris/command-services';
import { FrameContext } from '@farris/devkit';
import { ResponseInfo, BefRepository } from '@farris/bef';
import { map ,switchMap} from 'rxjs/operators'

@Injectable()
export class DGMOMGLHQYSYMBZGLFormFrmAddActEmployeeService {
  constructor(
    private beActionService: BeActionService,
        private frameContext:FrameContext,
        private formLoadingService:FormLoadingService
  ) {}
  
  /**
   * 添加人员
   * @remarks 
   * @returns 
   */
  addActEmployee() { 
        const restService = this.beActionService.getRestService();
        const currentid=this.frameContext.bindingData["id"];
        const employeeids = this.frameContext.uiState["employeeids"].toString();
          const body = {
            requestInfo: restService.buildRequestInfo(), //注意是小写
            userids: employeeids,
            actid:currentid
        };
        const actionUri = 'addactemployee';//这里的值填写的是eapi的URI末尾的值
        this.formLoadingService.show();//显示加载数据图标
        const repository = this.frameContext.repository as BefRepository<any>;
        //调用vo上自定义动作
        const action$ = this.beActionService.invokeAction(actionUri, 'PUT', null, null, body);
        return action$.pipe(switchMap(() => {
                this.formLoadingService.hide();//隐藏加载数据图标
                return this.frameContext.repository.updateById(currentid);//更新当前数据，此处是更新一条数据，如果不是主从数据不需要这样写，如果是列表，可以调用load进行数据刷新。
            }))
        }
    }
