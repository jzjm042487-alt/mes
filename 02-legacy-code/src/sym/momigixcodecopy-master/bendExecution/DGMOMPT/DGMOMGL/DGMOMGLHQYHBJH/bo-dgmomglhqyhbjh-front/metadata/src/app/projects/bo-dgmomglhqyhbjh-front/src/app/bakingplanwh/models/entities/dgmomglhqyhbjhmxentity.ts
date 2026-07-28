
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLLJJCKGLKCMX7cb9Entity } from './dgmomglljjckglkcmx7cb9entity';
import { DGMOMGLLJJCKGLJCSJWH854aEntity } from './dgmomglljjckgljcsjwh854aentity';
import { DGMOMGLCLFSCGLD2b0Entity } from './dgmomglclfscgld2b0entity';

@NgEntity({
    originalCode: "DGMOMGLHQYHBJHMX",
    nodeCode: "dgmomglhqyhbjhmxs",
    allowEmpty: false
})
export class DGMOMGLHQYHBJHMXEntity extends Entity {

    @NgField({
        originalDataField: 'ID',
        dataField: 'id',
        primary: true,
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    id: string;

    @NgField({
        originalDataField: 'ParentID',
        dataField: 'parentID',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'ParentID',

        validRules: [
            {
                type: 'required',
                constraints: [true],
            },
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    parentID: string;

    @NgField({
        originalDataField: 'MomNotes',
        dataField: 'momNotes',
        originalDataFieldType: 'Text',
        initValue: '',
        path: 'MomNotes',
    })
    momNotes: any;

    @NgField({
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomAvailableStock',
        dataField: 'momAvailableStock',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomAvailableStock',
    })
    momAvailableStock: any;

    @NgField({
        originalDataField: 'MomBakedInventory',
        dataField: 'momBakedInventory',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBakedInventory',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    momBakedInventory: string;

    @NgField({
        originalDataField: 'MomBy',
        dataField: 'momBy',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'MomBy',

        validRules: [
            {
                type: 'maxLength',
                constraints: [200],
                message: '最大长度为200',
            }
        ]
    })
    momBy: string;

    @NgField({
        originalDataField: 'MomNetRequirement',
        dataField: 'momNetRequirement',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNetRequirement',
    })
    momNetRequirement: any;

    @NgField({
        originalDataField: 'DedicatedQuantity',
        dataField: 'dedicatedQuantity',
        originalDataFieldType: 'String',
        initValue: '',
        path: 'DedicatedQuantity',

        validRules: [
            {
                type: 'maxLength',
                constraints: [36],
                message: '最大长度为36',
            }
        ]
    })
    dedicatedQuantity: string;

    @NgObject({
        dataField: 'momInventory',
        originalDataField: 'MomInventory',
        type: DGMOMGLLJJCKGLKCMX7cb9Entity
    })
    momInventory: DGMOMGLLJJCKGLKCMX7cb9Entity;
    @NgObject({
        dataField: 'momMaterialID',
        originalDataField: 'MomMaterialID',
        type: DGMOMGLLJJCKGLJCSJWH854aEntity
    })
    momMaterialID: DGMOMGLLJJCKGLJCSJWH854aEntity;
    @NgObject({
        dataField: 'momProductionOrderId',
        originalDataField: 'MomProductionOrderId',
        type: DGMOMGLCLFSCGLD2b0Entity
    })
    momProductionOrderId: DGMOMGLCLFSCGLD2b0Entity;
}