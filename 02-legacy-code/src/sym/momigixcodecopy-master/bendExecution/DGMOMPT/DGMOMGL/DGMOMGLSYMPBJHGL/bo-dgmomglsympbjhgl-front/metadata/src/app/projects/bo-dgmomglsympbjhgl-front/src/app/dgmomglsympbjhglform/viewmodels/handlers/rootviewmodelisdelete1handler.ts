
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { ListDataService as ListDataService1 } from '@farris/command-services';
import { DGMOMGLSYMPBJHGLFormFrmControllerService as DGMOMGLSYMPBJHGLFormFrmControllerService1 } from '../../services/dgmomglsympbjhglform_frm_controller';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelisDelete1'
})
export class rootviewmodelisDelete1Handler extends CommandHandler {
    constructor(
        public _ListDataService1: ListDataService1,
        public _DGMOMGLSYMPBJHGLFormFrmControllerService1: DGMOMGLSYMPBJHGLFormFrmControllerService1
    ) {
        super();
    }

    schedule() {
        this.addTask('isDelete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/id}', 
                '{COMMAND~/params/flag}'
                    ];
            return this.invoke(this._DGMOMGLSYMPBJHGLFormFrmControllerService1, 'isDelete', args, context);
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