
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { DGMOMGLSYMXTSJSBLXWHFormFrmControllerService as DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1 } from '../../services/dgmomglsymxtsjsblxwhform_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmethod1'
})
export class Modalcontainer7178dgmomglsymxtsjsblxwhformrootviewmodelmethod1Handler extends CommandHandler {
    constructor(
        public _DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1: DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1,
        public _CardDataService1: CardDataService1,
        public _StateMachineService1: StateMachineService1
    ) {
        super();
    }

    schedule() {
        this.addTask('add', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'add', args, context);
        });

        this.addTask('method', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._DGMOMGLSYMXTSJSBLXWHFormFrmControllerService1, 'method', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('add', 'method', `1==1`);
        this.addLink('method', 'transit', `1==1`);
    }
}