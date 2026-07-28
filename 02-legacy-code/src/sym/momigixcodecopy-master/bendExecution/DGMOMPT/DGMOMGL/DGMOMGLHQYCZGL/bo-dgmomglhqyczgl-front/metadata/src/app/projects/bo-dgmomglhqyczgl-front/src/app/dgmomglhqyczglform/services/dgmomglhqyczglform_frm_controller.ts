import { Injectable } from '@angular/core';
import { FrameContext } from '@farris/devkit';
import { BefRepository, ResponseInfo } from '@farris/bef';
import { BeActionService, FormMessageService, CommandService } from '@farris/command-services';
import { tap, switchMap } from 'rxjs/operators';
import { of } from 'rxjs/observable/of';
@Injectable()
export class DGMOMGLHQYCZGLFormFrmControllerService {
  constructor(private frameContext: FrameContext,
    private beActionService: BeActionService,
    private messageService: FormMessageService,
    private commandService: CommandService,) { }
  /**
* 判断是否选择多条并打开弹框
* @param id 数据id
* @param method 需要调用的方法
* @remarks 
* @returns 
*/
  selectOpenTk(id, method): any {
    if (id.length !== 1) {
      return this.messageService.info("请选择一条数据!");
    } else {
      this.commandService.execute("RemoveRows1");
    }
  }
}
