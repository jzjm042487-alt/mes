
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveClick',
        token: 'TKSTJLMXWH-4108945956',
        params: {
        }
    })
    public saveClick() {  }
}