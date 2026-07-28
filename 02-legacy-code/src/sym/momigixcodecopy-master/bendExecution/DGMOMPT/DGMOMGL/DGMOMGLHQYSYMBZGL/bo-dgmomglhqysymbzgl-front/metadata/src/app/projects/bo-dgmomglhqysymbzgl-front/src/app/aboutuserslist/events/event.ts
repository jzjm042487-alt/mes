
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 取消关联 */
    @NgDeclaration({
        name: 'cancelclick',
        token: 'AboutUsersList-9101375148',
        params: {
        }
    })
    public cancelclick() {  }
}