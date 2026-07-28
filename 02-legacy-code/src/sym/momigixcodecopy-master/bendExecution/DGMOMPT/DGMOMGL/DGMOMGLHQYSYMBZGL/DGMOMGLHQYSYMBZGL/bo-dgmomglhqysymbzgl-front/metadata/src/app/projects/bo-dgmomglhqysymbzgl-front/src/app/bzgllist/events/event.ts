
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 行切换事件 */
    @NgDeclaration({
        name: 'selectChange',
        token: 'BZGLList-2067264201',
        params: {
            "mainId": "{DATA~/data-grid-component/id}"
        }
    })
    public selectChange() {  }
}