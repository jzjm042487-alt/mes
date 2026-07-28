
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 确认关联用户 */
    @NgDeclaration({
        name: 'sureclick',
        token: 'userConnectCard-1468925061',
        params: {
        }
    })
    public sureclick() {  }
}