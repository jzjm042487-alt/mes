
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLHQySBCNFrmControllerService as DGMOMGLHQySBCNFrmControllerService1 } from '../../services/dgmomglhqysbcn_frm_controller';
import { ListDataService as ListDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'leftdatagridcomponentviewmodeldelete1'
})
export class leftdatagridcomponentviewmodeldelete1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLHQySBCNFrmControllerService1: DGMOMGLHQySBCNFrmControllerService1,
        public _ListDataService1: ListDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('delete', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/mainid}', 
                '{COMMAND~/params/sonid}'
                    ];
            return this.invoke(this._DGMOMGLHQySBCNFrmControllerService1, 'delete', args, context);
        });

        this.addTask('refresh', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/loadCmdName}', 
                '{COMMAND~/params/loadCmdFrameId}'
                    ];
            return this.invoke(this._ListDataService1, 'refresh', args, context);
        });

        this.addLink('delete', 'refresh', `1==1`);
    }
}