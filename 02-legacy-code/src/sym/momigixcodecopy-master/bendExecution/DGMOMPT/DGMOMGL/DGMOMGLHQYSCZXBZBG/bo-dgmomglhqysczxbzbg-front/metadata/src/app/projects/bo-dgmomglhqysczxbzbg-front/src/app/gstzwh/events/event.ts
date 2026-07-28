
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveClick',
        token: 'GSTZWH-3112007568',
        params: {
        }
    })
    public saveClick() {  }
}