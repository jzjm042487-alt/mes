
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存事件 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'GCJMSYMQYGLWHForm-2118997268',
        params: {
        }
    })
    public SaveClick() {  }
}