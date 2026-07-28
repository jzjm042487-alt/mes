
import { Entity, NgField, NgObject, EntityList, NgList, NgDynamic, DynamicEntity, NgEntity } from '@farris/devkit';
import { AdministrativeInfo4d23Entity } from './administrativeinfo4d23entity';
import { DgFgmComponent3d3eEntity } from './dgfgmcomponent3d3eentity';
import { GspUserEa1aEntity } from './gspuserea1aentity';
import { DGMOMGLSYMLJCRKBBA2f2Entity } from './dgmomglsymljcrkbba2f2entity';

@NgEntity({
    originalCode: "DGMOMGLSYMLJPDMX",
    nodeCode: "dgmomglsymljpdmxs"
})
export class DGMOMGLSYMLJPDMXEntity extends Entity {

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
        type: AdministrativeInfo4d23Entity
    })
    momCreateEdit: AdministrativeInfo4d23Entity;
    @NgObject({
        dataField: 'momPartId',
        originalDataField: 'MomPartId',
        type: DgFgmComponent3d3eEntity
    })
    momPartId: DgFgmComponent3d3eEntity;
    @NgObject({
        dataField: 'momEmployee',
        originalDataField: 'MomEmployee',
        type: GspUserEa1aEntity
    })
    momEmployee: GspUserEa1aEntity;
    @NgObject({
        dataField: 'momBBId',
        originalDataField: 'MomBBId',
        type: DGMOMGLSYMLJCRKBBA2f2Entity
    })
    momBBId: DGMOMGLSYMLJCRKBBA2f2Entity;
}