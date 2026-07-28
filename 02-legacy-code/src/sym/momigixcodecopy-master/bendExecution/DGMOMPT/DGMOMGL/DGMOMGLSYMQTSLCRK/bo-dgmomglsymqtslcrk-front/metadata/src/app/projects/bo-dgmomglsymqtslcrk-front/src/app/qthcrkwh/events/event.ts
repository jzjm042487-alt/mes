
import { Injectable } from "@angular/core";
import { NgDeclaration, Declaration } from "@farris/devkit";

@Injectable()
export class EventDeclaration extends Declaration {
    /* 点击保存 */
    @NgDeclaration({
        name: 'saveclick',
        token: 'QTHCRKWH-7723638869',
        params: {
        }
    })
    public saveclick() {  }
    /* 存草稿 */
    @NgDeclaration({
        name: 'cuncaogao',
        token: 'QTHCRKWH-7723631602',
        params: {
        }
    })
    public cuncaogao() {  }
}