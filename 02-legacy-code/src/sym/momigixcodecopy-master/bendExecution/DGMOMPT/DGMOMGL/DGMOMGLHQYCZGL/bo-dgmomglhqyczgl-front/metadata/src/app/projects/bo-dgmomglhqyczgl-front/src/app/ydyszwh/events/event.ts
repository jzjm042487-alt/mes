
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveClick',
        token: 'YDYSZWH-2155316191',
        params: {
        }
    })
    public saveClick() {  }
}