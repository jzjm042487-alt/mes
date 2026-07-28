
import { Injectable } from '@angular/core';
import { CommandHandler, NgCommandHandler, CommandContext } from '@farris/devkit';

import { BindingDataService as BindingDataService1 } from '@farris/command-services';
import { PaginationService as PaginationService1 } from '@farris/command-services';
import { CardDataService as CardDataService1 } from '@farris/command-services';

@Injectable()
@NgCommandHandler({
    commandName: 'rightdatagridcomponentviewmodelLoadSubList1'
})
export class rightdatagridcomponentviewmodelLoadSubList1Handler extends CommandHandler {
    constructor(
        public _BindingDataService1: BindingDataService1,
        public _PaginationService1: PaginationService1,
        public _CardDataService1: CardDataService1
    ) {
        super();
    }

    schedule() {
        this.addTask('setCurrentId', (context: CommandContext) => {
            const args = [
                '{COMMAND~/params/fid}', 
                '{COMMAND~/params/frameId}'
                    ];
            return this.invoke(this._BindingDataService1, 'setCurrentId', args, context);
        });

        this.addTask('resetChildrenPagination', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._PaginationService1, 'resetChildrenPagination', args, context);
        });

        this.addTask('update', (context: CommandContext) => {
            const args = [];
            return this.invoke(this._CardDataService1, 'update', args, context);
        });

        this.addLink('setCurrentId', 'resetChildrenPagination', `1==1`);
        this.addLink('resetChildrenPagination', 'update', `1==1`);
    }
}