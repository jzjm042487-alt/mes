
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击确认 */
    @NgDeclaration({
        name: 'sureClick',
        token: 'ReportDeviceCon-6485505124',
        params: {
        }
    })
    public sureClick() {  }
}