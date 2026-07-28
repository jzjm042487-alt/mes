
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'WorkProcessmainCard-8240099413',
        params: {
        }
    })
    public saveclick() {  }
}