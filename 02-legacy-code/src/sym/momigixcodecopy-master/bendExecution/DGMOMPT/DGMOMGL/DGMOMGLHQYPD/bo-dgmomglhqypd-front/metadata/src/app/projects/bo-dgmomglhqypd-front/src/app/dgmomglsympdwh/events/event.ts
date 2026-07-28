
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'DGMOMGLSYMPDWH-7802263690',
        params: {
        }
    })
    public saveclick() {  }
    /* 编辑点击保存 */
    @NgDeclaration({
        name: 'editsaveclick',
        token: 'DGMOMGLSYMPDWH-7802264036',
        params: {
        }
    })
    public editsaveclick() {  }
}