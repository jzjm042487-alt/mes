
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQYSYMBZGLFormFrmControllerService as DGMOMGLHQYSYMBZGLFormFrmControllerService1 } from '../../services/dgmomglhqysymbzglform_frm_controller';
import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelisDelete1'
})
export class rootviewmodelisDelete1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQYSYMBZGLFormFrmControllerService1: DGMOMGLHQYSYMBZGLFormFrmControllerService1,
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('isDelete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainIds}', 
                '{COMMAND~/params/flag}', 
                '{COMMAND~/params/logo}', 
                '{COMMAND~/params/sonIds}'
                    ];
            return this.invoke(this._DGMOMGLHQYSYMBZGLFormFrmControllerService1, 'isDelete', args, context);
        });

        this.addTask('refresh', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/loadCmdName}', 
                '{COMMAND~/params/loadCmdFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refresh', args, context);
        });

        this.addLink('isDelete', 'refresh', `1==1`);
    }
}