
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'DGMOMHQYBCGLWHForm-8698995134',
        params: {
        }
    })
    public SaveClick() {  }
}