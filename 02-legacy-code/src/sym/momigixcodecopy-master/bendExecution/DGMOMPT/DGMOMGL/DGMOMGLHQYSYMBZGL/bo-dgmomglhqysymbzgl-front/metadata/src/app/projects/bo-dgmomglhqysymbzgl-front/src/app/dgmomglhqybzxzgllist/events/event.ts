
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 行切换事件 */
    @NgDeclaration({
        name: 'onChange',
        token: 'DGMOMGLHQYBZXZGLList-3126738044',
        params: {
            "mainId": "{DATA~/root-component/id}"
        }
    })
    public onChange() {  }
}