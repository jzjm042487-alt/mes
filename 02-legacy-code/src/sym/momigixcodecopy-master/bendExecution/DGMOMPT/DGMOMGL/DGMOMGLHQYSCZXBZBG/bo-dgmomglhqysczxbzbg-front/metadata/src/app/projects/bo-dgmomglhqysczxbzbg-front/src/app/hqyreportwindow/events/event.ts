
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击事件 */
    @NgDeclaration({
        name: 'windowsClick',
        token: 'HqyReportWindow-6858413851',
        params: {
        }
    })
    public windowsClick() {  }
}