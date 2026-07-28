
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { Modalcontainer4053ljpdrwwhAdministrativeInfo9741Entity } from './administrativeinfo9741entity';
import { Modalcontainer4053ljpdrwwhDgFgmComponent3d3eEntity } from './dgfgmcomponent3d3eentity';
import { Modalcontainer4053ljpdrwwhGspUserEa1aEntity } from './gspuserea1aentity';
import { Modalcontainer4053ljpdrwwhDGMOMGLSYMLJCRKBBA2f2Entity } from './dgmomglsymljcrkbba2f2entity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJPDMX",
    nodeCode: "dgmomglsymljpdmxs"
})
export class Modalcontainer4053ljpdrwwhDGMOMGLSYMLJPDMXEntity extends Entity {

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
        originalDataField: 'MomNumber',
        dataField: 'momNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomNumber',
    })
    momNumber: any;

    @NgField({
        originalDataField: 'MomYKNumber',
        dataField: 'momYKNumber',
        originalDataFieldType: 'Number',
        initValue: 0,
        path: 'MomYKNumber',
    })
    momYKNumber: any;

    @NgObject({
        dataField: 'momCreateEdit',
        originalDataField: 'MomCreateEdit',
        type: Modalcontainer4053ljpdrwwhAdministrativeInfo9741Entity
    })
    momCreateEdit: Modalcontainer4053ljpdrwwhAdministrativeInfo9741Entity;
    @NgObject({
        dataField: 'momPartId',
        originalDataField: 'MomPartId',
        type: Modalcontainer4053ljpdrwwhDgFgmComponent3d3eEntity
    })
    momPartId: Modalcontainer4053ljpdrwwhDgFgmComponent3d3eEntity;
    @NgObject({
        dataField: 'momEmployee',
        originalDataField: 'MomEmployee',
        type: Modalcontainer4053ljpdrwwhGspUserEa1aEntity
    })
    momEmployee: Modalcontainer4053ljpdrwwhGspUserEa1aEntity;
    @NgObject({
        dataField: 'momBBId',
        originalDataField: 'MomBBId',
        type: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJCRKBBA2f2Entity
    })
    momBBId: Modalcontainer4053ljpdrwwhDGMOMGLSYMLJCRKBBA2f2Entity;
}