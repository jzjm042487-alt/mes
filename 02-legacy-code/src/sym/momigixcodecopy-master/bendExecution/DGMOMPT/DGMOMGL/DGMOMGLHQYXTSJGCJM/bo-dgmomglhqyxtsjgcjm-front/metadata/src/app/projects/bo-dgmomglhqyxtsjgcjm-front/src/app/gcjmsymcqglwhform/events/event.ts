
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存事件 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'GCJMSYMCQGLWHForm-4939554848',
        params: {
        }
    })
    public SaveClick() {  }
}