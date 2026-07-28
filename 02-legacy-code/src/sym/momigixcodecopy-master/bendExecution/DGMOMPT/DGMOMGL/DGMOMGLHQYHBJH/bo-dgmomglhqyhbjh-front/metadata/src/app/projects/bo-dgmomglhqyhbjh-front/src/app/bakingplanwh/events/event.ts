
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 保存加载刷新 */
    @NgDeclaration({
        name: 'SaveClick',
        token: 'bakingPlanWH-2463814392',
        params: {
        }
    })
    public SaveClick() {  }
}