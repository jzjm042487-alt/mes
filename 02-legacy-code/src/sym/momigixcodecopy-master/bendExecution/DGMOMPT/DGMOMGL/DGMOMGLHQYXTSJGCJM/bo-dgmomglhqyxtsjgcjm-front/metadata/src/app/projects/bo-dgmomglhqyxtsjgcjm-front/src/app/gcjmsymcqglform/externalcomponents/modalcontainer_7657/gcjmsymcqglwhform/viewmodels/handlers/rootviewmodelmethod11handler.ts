
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { GCJMSYMCQGLWHFormFrmControllerService as GCJMSYMCQGLWHFormFrmControllerService1 } from '../../services/gcjmsymcqglwhform_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelmethod11'
})
export class Modalcontainer7657gcjmsymcqglwhformrootviewmodelmethod11Handler extends CommandHandler {
    constructor(
        public _GCJMSYMCQGLWHFormFrmControllerService1: GCJMSYMCQGLWHFormFrmControllerService1,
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

        this.addTask('method1', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._GCJMSYMCQGLWHFormFrmControllerService1, 'method1', args, context);
        });

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addLink('add', 'method1', `1==1`);
        this.addLink('method1', 'transit', `1==1`);
    }
}