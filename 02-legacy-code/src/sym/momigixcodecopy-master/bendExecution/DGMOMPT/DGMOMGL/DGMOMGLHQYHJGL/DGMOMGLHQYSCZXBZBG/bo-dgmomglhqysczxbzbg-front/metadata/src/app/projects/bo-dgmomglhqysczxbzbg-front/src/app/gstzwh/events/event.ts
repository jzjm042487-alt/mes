
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveClick',
        token: 'GSTZWH-1641081111',
        params: {
        }
    })
    public saveClick() {  }
}