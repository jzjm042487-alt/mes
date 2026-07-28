
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { DGMOMGLHQYBZGL717bEntity } from './dgmomglhqybzgl717bentity';
import { AdministrativeInfo8bb9Entity } from './administrativeinfo8bb9entity';

@NgEntity({
    originalCode: "progrouppermx",
    nodeCode: "progrouppermxs",
    allowEmpty: true
})
export class ProgrouppermxEntity extends Entity {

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
        originalDataField: 'MomDataState',
        dataField: 'momDataState',
        originalDataFieldType: 'Boolean',
        initValue: false,
        path: 'MomDataState',
    })
    momDataState: any;

    @NgField({
        originalDataField: 'DistributionRatio',
        dataField: 'distributionRatio',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'DistributionRatio',
    })
    distributionRatio: any;

    @NgObject({
        dataField: 'teamGroup',
        originalDataField: 'TeamGroup',
        type: DGMOMGLHQYBZGL717bEntity
    })
    teamGroup: DGMOMGLHQYBZGL717bEntity;
    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: AdministrativeInfo8bb9Entity
    })
    momCreateEdit: AdministrativeInfo8bb9Entity;
}