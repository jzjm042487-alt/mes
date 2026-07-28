
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 维护点击保存 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'DGMOMGLSYMBZGLWHForm-8337042012',
        params: {
        }
    })
    public SaveClick() {  }
}