
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { LJRKWHFrmControllerService as LJRKWHFrmControllerService1 } from '../../services/ljrkwh_frm_controller';
import { CardDataService as CardDataService1 } from '@farris/command-services';
import { StateMachineService as StateMachineService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rootviewmodelinitadd1'
})
export class Modalcontainer6460ljrkwhrootviewmodelinitadd1Handler extends CommandHandler {
    constructor(
        public _LJRKWHFrmControllerService1: LJRKWHFrmControllerService1,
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

        this.addTask('transit', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/action}'
                    ];
            return this.invoke(this._StateMachineService1, 'transit', args, context);
        });

        this.addTask('initadd', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._LJRKWHFrmControllerService1, 'initadd', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('add', 'transit', `1==1`);
        this.addLink('transit', 'initadd', `1==1`);
        this.addLink('initadd', 'update', `1==1`);
    }
}