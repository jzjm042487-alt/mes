import { Injectable } from '@angular/core';
import {  BeActionService, FormMessageService ,CommandService} from '@farris/command-services';

@Injectable()
export class DgYjyChangeFactorsFromZFrmControllerService {
  constructor(
          private messageService: FormMessageService,
         private commandService: CommandService
  ) {}

  /**
   * 判断是否选择多条并打开弹框
   * @param id 数据id
   * @param method 需要调用的方法
   * @remarks 
   * @returns 
   */
  selectOpenTk(id,method): any {
    if(id.length!==1){
      return this.messageService.info("请选择一条数据!");
    }else{
      this.commandService.execute(method);
    }
  }
}