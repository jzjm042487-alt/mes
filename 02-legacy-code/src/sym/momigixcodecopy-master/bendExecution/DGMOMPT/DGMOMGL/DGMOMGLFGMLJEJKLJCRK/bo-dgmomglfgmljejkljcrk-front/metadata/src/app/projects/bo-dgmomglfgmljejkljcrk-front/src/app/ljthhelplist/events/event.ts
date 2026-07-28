
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 添加数据 */
    @NgDeclaration({
        name: 'addclick',
        token: 'LJTHHelpList-5401209990',
        params: {
            "selectinfo": "{UISTATE~/#{root-component}/selectdatas}"
        }
    })
    public addclick() {  }
}