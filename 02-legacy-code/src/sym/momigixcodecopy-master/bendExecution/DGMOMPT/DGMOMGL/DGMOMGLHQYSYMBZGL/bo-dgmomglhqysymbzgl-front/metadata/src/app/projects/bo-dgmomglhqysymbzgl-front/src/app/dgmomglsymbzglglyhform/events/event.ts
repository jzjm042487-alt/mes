
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 关联人员点击保存 */
    @NgDeclaration({
        name: 'SaveClickEvent',
        token: 'DGMOMGLSYMBZGLGLYHForm-1135248158',
        params: {
            "employeeIds": "{UISTATE~/#{multi-select-component}/ids}"
        }
    })
    public SaveClickEvent() {  }
}