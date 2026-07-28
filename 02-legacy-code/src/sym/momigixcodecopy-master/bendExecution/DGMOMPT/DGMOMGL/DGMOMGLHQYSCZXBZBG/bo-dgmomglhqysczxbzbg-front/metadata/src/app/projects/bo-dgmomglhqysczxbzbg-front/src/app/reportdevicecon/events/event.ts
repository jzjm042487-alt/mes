
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击确认 */
    @NgDeclaration({
        name: 'sureClick',
        token: 'ReportDeviceCon-715972893',
        params: {
        }
    })
    public sureClick() {  }
}